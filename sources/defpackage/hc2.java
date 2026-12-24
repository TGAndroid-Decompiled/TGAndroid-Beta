package defpackage;

import android.graphics.Paint;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class hc2 extends jc2 {
    public dzb H0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public xh7 getCurrentPosition() {
        return null;
    }

    @Override
    public fe2 getItemType() {
        return fe2.M;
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
    public final q8 i0(fi7 fi7Var, boolean z) {
        int i;
        String valueOf;
        boolean o;
        int i2;
        dzb dzbVar = this.H0;
        if (dzbVar == null) {
            dzbVar = new dzb(getCurrentAccount(), this, getResourcesProvider());
            this.H0 = dzbVar;
        }
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) fi7Var.k.action;
        dzbVar.e = tL_messageActionSuggestBirthday.birthday;
        z4c z4cVar = new z4c(TextUtils.concat(fi7Var.v, ":"), 13.0f, null);
        z4cVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        z4cVar.a();
        z4cVar.o(dzbVar.getWidth() - cn.M(32.0f));
        dzbVar.f = z4cVar;
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            i = 3;
        } else {
            i = 2;
        }
        z4c[] z4cVarArr = new z4c[i];
        dzbVar.g = z4cVarArr;
        dzbVar.h = new z4c[i];
        z4cVarArr[0] = new z4c(xo6.M0(2131751597, null), 11.0f, null);
        dzbVar.h[0] = new z4c(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, cn.o());
        dzbVar.g[1] = new z4c(xo6.M0(2131751596, null), 11.0f, null);
        z4c[] z4cVarArr2 = dzbVar.h;
        int i3 = tL_messageActionSuggestBirthday.birthday.month - 1;
        int[] iArr = {2131748725, 2131750752, 2131748319, 2131754126, 2131748298, 2131748703, 2131748705, 2131753849, 2131745118, 2131747392, 2131747397, 2131751528};
        if (i3 >= 0 && i3 < 12) {
            valueOf = xo6.M0(iArr[i3], null);
        } else {
            valueOf = String.valueOf(i3);
        }
        z4cVarArr2[1] = new z4c(valueOf, 11.0f, cn.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            dzbVar.g[2] = new z4c(xo6.M0(2131751592, null), 11.0f, null);
            dzbVar.h[2] = new z4c(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, cn.o());
        }
        dzbVar.i = !fi7Var.a4();
        h8c h8cVar = dzbVar.c;
        if (h8cVar != null) {
            o = h8cVar.a();
        } else {
            o = l8c.I.o();
        }
        Paint paint = dzbVar.l;
        if (o) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        paint.setColor(l8c.q1(0.12f, i2));
        dzbVar.j = new z4c(xo6.M0(2131743841, null), 14.0f, cn.o());
        return this.H0;
    }
}
