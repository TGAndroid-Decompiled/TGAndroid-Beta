package defpackage;

import android.graphics.Paint;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class fc2 extends hc2 {
    public xxb H0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public ih7 getCurrentPosition() {
        return null;
    }

    @Override
    public ee2 getItemType() {
        return ee2.M;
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
    public final q8 i0(qh7 qh7Var, boolean z) {
        int i;
        String valueOf;
        boolean o;
        int i2;
        xxb xxbVar = this.H0;
        if (xxbVar == null) {
            xxbVar = new xxb(getCurrentAccount(), this, getResourcesProvider());
            this.H0 = xxbVar;
        }
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) qh7Var.k.action;
        xxbVar.e = tL_messageActionSuggestBirthday.birthday;
        t3c t3cVar = new t3c(TextUtils.concat(qh7Var.v, ":"), 13.0f, null);
        t3cVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        t3cVar.a();
        t3cVar.o(xxbVar.getWidth() - cn.M(32.0f));
        xxbVar.f = t3cVar;
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            i = 3;
        } else {
            i = 2;
        }
        t3c[] t3cVarArr = new t3c[i];
        xxbVar.g = t3cVarArr;
        xxbVar.h = new t3c[i];
        t3cVarArr[0] = new t3c(uo6.M0(2131751597, null), 11.0f, null);
        xxbVar.h[0] = new t3c(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, cn.o());
        xxbVar.g[1] = new t3c(uo6.M0(2131751596, null), 11.0f, null);
        t3c[] t3cVarArr2 = xxbVar.h;
        int i3 = tL_messageActionSuggestBirthday.birthday.month - 1;
        int[] iArr = {2131748728, 2131750752, 2131748322, 2131754126, 2131748301, 2131748706, 2131748708, 2131753849, 2131745121, 2131747395, 2131747400, 2131751528};
        if (i3 >= 0 && i3 < 12) {
            valueOf = uo6.M0(iArr[i3], null);
        } else {
            valueOf = String.valueOf(i3);
        }
        t3cVarArr2[1] = new t3c(valueOf, 11.0f, cn.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            xxbVar.g[2] = new t3c(uo6.M0(2131751592, null), 11.0f, null);
            xxbVar.h[2] = new t3c(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, cn.o());
        }
        xxbVar.i = !qh7Var.a4();
        z6c z6cVar = xxbVar.c;
        if (z6cVar != null) {
            o = z6cVar.a();
        } else {
            o = d7c.I.o();
        }
        Paint paint = xxbVar.l;
        if (o) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        paint.setColor(d7c.q1(0.12f, i2));
        xxbVar.j = new t3c(uo6.M0(2131743844, null), 14.0f, cn.o());
        return this.H0;
    }
}
