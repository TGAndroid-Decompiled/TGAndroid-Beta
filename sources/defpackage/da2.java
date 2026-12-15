package defpackage;

import android.graphics.Paint;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class da2 extends fa2 {
    public zob E0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public ta7 getCurrentPosition() {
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
    public final q8 j0(bb7 bb7Var, boolean z) {
        int i;
        String valueOf;
        boolean o;
        int i2;
        zob zobVar = this.E0;
        if (zobVar == null) {
            zobVar = new zob(getCurrentAccount(), this, getResourcesProvider());
            this.E0 = zobVar;
        }
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) bb7Var.k.action;
        zobVar.e = tL_messageActionSuggestBirthday.birthday;
        vub vubVar = new vub(TextUtils.concat(bb7Var.v, ":"), 13.0f, null);
        vubVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        vubVar.a();
        vubVar.o(zobVar.getWidth() - bm.M(32.0f));
        zobVar.f = vubVar;
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            i = 3;
        } else {
            i = 2;
        }
        vub[] vubVarArr = new vub[i];
        zobVar.g = vubVarArr;
        zobVar.h = new vub[i];
        vubVarArr[0] = new vub(ii6.M0(2131751633, null), 11.0f, null);
        zobVar.h[0] = new vub(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, bm.o());
        zobVar.g[1] = new vub(ii6.M0(2131751632, null), 11.0f, null);
        vub[] vubVarArr2 = zobVar.h;
        int i3 = tL_messageActionSuggestBirthday.birthday.month - 1;
        int[] iArr = {2131748807, 2131750788, 2131748401, 2131754158, 2131748380, 2131748785, 2131748787, 2131753881, 2131745199, 2131747472, 2131747477, 2131751564};
        if (i3 >= 0 && i3 < 12) {
            valueOf = ii6.M0(iArr[i3], null);
        } else {
            valueOf = String.valueOf(i3);
        }
        vubVarArr2[1] = new vub(valueOf, 11.0f, bm.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            zobVar.g[2] = new vub(ii6.M0(2131751628, null), 11.0f, null);
            zobVar.h[2] = new vub(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, bm.o());
        }
        zobVar.i = !bb7Var.Q3();
        ayb aybVar = zobVar.c;
        if (aybVar != null) {
            o = aybVar.a();
        } else {
            o = eyb.I.o();
        }
        Paint paint = zobVar.l;
        if (o) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        paint.setColor(eyb.p1(0.12f, i2));
        zobVar.j = new vub(ii6.M0(2131743951, null), 14.0f, bm.o());
        return this.E0;
    }
}
