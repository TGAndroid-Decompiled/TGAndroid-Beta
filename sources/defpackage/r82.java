package defpackage;

import android.graphics.Paint;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
public final class r82 extends t82 {
    public ae H0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public r77 getCurrentPosition() {
        return null;
    }

    @Override
    public na2 getItemType() {
        return na2.M;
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
    public final q8 i0(z77 z77Var, boolean z) {
        int i;
        String valueOf;
        boolean o;
        int i2;
        ae aeVar = this.H0;
        if (aeVar == null) {
            aeVar = new ae(getCurrentAccount(), this, getResourcesProvider());
            this.H0 = aeVar;
        }
        sdc sdcVar = (sdc) z77Var.k.action;
        aeVar.f = sdcVar.birthday;
        ore oreVar = new ore(TextUtils.concat(z77Var.v, ":"), 13.0f, null);
        oreVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        oreVar.a();
        oreVar.o(aeVar.getWidth() - pm.M(32.0f));
        aeVar.g = oreVar;
        if ((sdcVar.birthday.flags & 1) != 0) {
            i = 3;
        } else {
            i = 2;
        }
        ore[] oreVarArr = new ore[i];
        aeVar.h = oreVarArr;
        aeVar.i = new ore[i];
        oreVarArr[0] = new ore(rf6.M0(2131751597, null), 11.0f, null);
        ((ore[]) aeVar.i)[0] = new ore(String.valueOf(sdcVar.birthday.day), 11.0f, pm.o());
        ((ore[]) aeVar.h)[1] = new ore(rf6.M0(2131751596, null), 11.0f, null);
        ore[] oreVarArr2 = (ore[]) aeVar.i;
        int i3 = sdcVar.birthday.month - 1;
        int[] iArr = {2131748728, 2131750752, 2131748289, 2131754126, 2131748268, 2131748706, 2131748708, 2131753849, 2131745088, 2131747362, 2131747367, 2131751528};
        if (i3 >= 0 && i3 < 12) {
            valueOf = rf6.M0(iArr[i3], null);
        } else {
            valueOf = String.valueOf(i3);
        }
        oreVarArr2[1] = new ore(valueOf, 11.0f, pm.o());
        if ((sdcVar.birthday.flags & 1) != 0) {
            ((ore[]) aeVar.h)[2] = new ore(rf6.M0(2131751592, null), 11.0f, null);
            ((ore[]) aeVar.i)[2] = new ore(String.valueOf(sdcVar.birthday.year), 11.0f, pm.o());
        }
        aeVar.b = !z77Var.c4();
        wue wueVar = (wue) aeVar.d;
        if (wueVar != null) {
            o = wueVar.a();
        } else {
            o = ave.I.o();
        }
        Paint paint = (Paint) aeVar.l;
        if (o) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        paint.setColor(ave.q1(0.12f, i2));
        aeVar.j = new ore(rf6.M0(2131743808, null), 14.0f, pm.o());
        return this.H0;
    }
}
