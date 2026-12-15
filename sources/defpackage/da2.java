package defpackage;

import android.graphics.Paint;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class da2 extends fa2 {
    public wob E0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public sa7 getCurrentPosition() {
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
    public final q8 j0(ab7 ab7Var, boolean z) {
        int i;
        String valueOf;
        boolean o;
        int i2;
        wob wobVar = this.E0;
        if (wobVar == null) {
            wobVar = new wob(getCurrentAccount(), this, getResourcesProvider());
            this.E0 = wobVar;
        }
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) ab7Var.k.action;
        wobVar.e = tL_messageActionSuggestBirthday.birthday;
        tub tubVar = new tub(TextUtils.concat(ab7Var.v, ":"), 13.0f, null);
        tubVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        tubVar.a();
        tubVar.o(wobVar.getWidth() - bm.M(32.0f));
        wobVar.f = tubVar;
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            i = 3;
        } else {
            i = 2;
        }
        tub[] tubVarArr = new tub[i];
        wobVar.g = tubVarArr;
        wobVar.h = new tub[i];
        tubVarArr[0] = new tub(hi6.M0(2131751633, null), 11.0f, null);
        wobVar.h[0] = new tub(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, bm.o());
        wobVar.g[1] = new tub(hi6.M0(2131751632, null), 11.0f, null);
        tub[] tubVarArr2 = wobVar.h;
        int i3 = tL_messageActionSuggestBirthday.birthday.month - 1;
        int[] iArr = {2131748807, 2131750788, 2131748401, 2131754158, 2131748380, 2131748785, 2131748787, 2131753881, 2131745199, 2131747472, 2131747477, 2131751564};
        if (i3 >= 0 && i3 < 12) {
            valueOf = hi6.M0(iArr[i3], null);
        } else {
            valueOf = String.valueOf(i3);
        }
        tubVarArr2[1] = new tub(valueOf, 11.0f, bm.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            wobVar.g[2] = new tub(hi6.M0(2131751628, null), 11.0f, null);
            wobVar.h[2] = new tub(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, bm.o());
        }
        wobVar.i = !ab7Var.Q3();
        yxb yxbVar = wobVar.c;
        if (yxbVar != null) {
            o = yxbVar.a();
        } else {
            o = cyb.I.o();
        }
        Paint paint = wobVar.l;
        if (o) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        paint.setColor(cyb.p1(0.12f, i2));
        wobVar.j = new tub(hi6.M0(2131743951, null), 14.0f, bm.o());
        return this.E0;
    }
}
