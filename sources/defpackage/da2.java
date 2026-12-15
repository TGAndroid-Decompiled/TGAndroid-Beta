package defpackage;

import android.graphics.Paint;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class da2 extends fa2 {
    public bpb E0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public va7 getCurrentPosition() {
        return null;
    }

    @Override
    public bc2 getItemType() {
        return bc2.J;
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
    public final q8 j0(db7 db7Var, boolean z) {
        int i;
        String valueOf;
        boolean o;
        int i2;
        bpb bpbVar = this.E0;
        if (bpbVar == null) {
            bpbVar = new bpb(getCurrentAccount(), this, getResourcesProvider());
            this.E0 = bpbVar;
        }
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) db7Var.k.action;
        bpbVar.e = tL_messageActionSuggestBirthday.birthday;
        xub xubVar = new xub(TextUtils.concat(db7Var.v, ":"), 13.0f, null);
        xubVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        xubVar.a();
        xubVar.o(bpbVar.getWidth() - bm.M(32.0f));
        bpbVar.f = xubVar;
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            i = 3;
        } else {
            i = 2;
        }
        xub[] xubVarArr = new xub[i];
        bpbVar.g = xubVarArr;
        bpbVar.h = new xub[i];
        xubVarArr[0] = new xub(ki6.M0(2131751633, null), 11.0f, null);
        bpbVar.h[0] = new xub(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, bm.o());
        bpbVar.g[1] = new xub(ki6.M0(2131751632, null), 11.0f, null);
        xub[] xubVarArr2 = bpbVar.h;
        int i3 = tL_messageActionSuggestBirthday.birthday.month - 1;
        int[] iArr = {2131748807, 2131750788, 2131748401, 2131754158, 2131748380, 2131748785, 2131748787, 2131753881, 2131745199, 2131747472, 2131747477, 2131751564};
        if (i3 >= 0 && i3 < 12) {
            valueOf = ki6.M0(iArr[i3], null);
        } else {
            valueOf = String.valueOf(i3);
        }
        xubVarArr2[1] = new xub(valueOf, 11.0f, bm.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            bpbVar.g[2] = new xub(ki6.M0(2131751628, null), 11.0f, null);
            bpbVar.h[2] = new xub(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, bm.o());
        }
        bpbVar.i = !db7Var.Q3();
        cyb cybVar = bpbVar.c;
        if (cybVar != null) {
            o = cybVar.a();
        } else {
            o = gyb.I.o();
        }
        Paint paint = bpbVar.l;
        if (o) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        paint.setColor(gyb.p1(0.12f, i2));
        bpbVar.j = new xub(ki6.M0(2131743951, null), 14.0f, bm.o());
        return this.E0;
    }
}
