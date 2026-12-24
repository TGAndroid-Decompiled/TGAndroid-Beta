package defpackage;

import android.graphics.Paint;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ca2 extends ea2 {
    public irb E0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public xb7 getCurrentPosition() {
        return null;
    }

    @Override
    public ac2 getItemType() {
        return ac2.J;
    }

    @Override
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override
    public final q8 j0(fc7 fc7Var, boolean z) {
        int i;
        String valueOf;
        boolean o;
        int i2;
        irb irbVar = this.E0;
        if (irbVar == null) {
            irbVar = new irb(getCurrentAccount(), this, getResourcesProvider());
            this.E0 = irbVar;
        }
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) fc7Var.k.action;
        irbVar.e = tL_messageActionSuggestBirthday.birthday;
        dxb dxbVar = new dxb(TextUtils.concat(fc7Var.v, ":"), 13.0f, null);
        dxbVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        dxbVar.a();
        dxbVar.o(irbVar.getWidth() - bm.M(32.0f));
        irbVar.f = dxbVar;
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            i = 3;
        } else {
            i = 2;
        }
        dxb[] dxbVarArr = new dxb[i];
        irbVar.g = dxbVarArr;
        irbVar.h = new dxb[i];
        dxbVarArr[0] = new dxb(wi6.M0(2131751630, null), 11.0f, null);
        irbVar.h[0] = new dxb(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, bm.o());
        irbVar.g[1] = new dxb(wi6.M0(2131751629, null), 11.0f, null);
        dxb[] dxbVarArr2 = irbVar.h;
        int i3 = tL_messageActionSuggestBirthday.birthday.month - 1;
        int[] iArr = {2131748758, 2131750785, 2131748352, 2131754158, 2131748331, 2131748736, 2131748738, 2131753881, 2131745149, 2131747423, 2131747428, 2131751561};
        if (i3 >= 0 && i3 < 12) {
            valueOf = wi6.M0(iArr[i3], null);
        } else {
            valueOf = String.valueOf(i3);
        }
        dxbVarArr2[1] = new dxb(valueOf, 11.0f, bm.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            irbVar.g[2] = new dxb(wi6.M0(2131751625, null), 11.0f, null);
            irbVar.h[2] = new dxb(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, bm.o());
        }
        irbVar.i = !fc7Var.Y3();
        k0c k0cVar = irbVar.c;
        if (k0cVar != null) {
            o = k0cVar.a();
        } else {
            o = p0c.I.o();
        }
        Paint paint = irbVar.l;
        if (o) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        paint.setColor(p0c.p1(0.12f, i2));
        irbVar.j = new dxb(wi6.M0(2131743872, null), 14.0f, bm.o());
        return this.E0;
    }
}
