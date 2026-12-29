package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class mk3 implements View.OnLongClickListener {
    public final byte a;
    public final an3 b;

    public mk3(an3 an3Var, byte b) {
        this.a = b;
        this.b = an3Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        byte b = this.a;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = an3Var.N2;
                if (an3Var.getParentActivity() == null) {
                    return false;
                }
                boolean z3 = !arrayList.isEmpty();
                boolean z4 = true;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long longValue = ((Long) arrayList.get(i3)).longValue();
                    if (z3 && longValue != an3Var.getUserConfig().e()) {
                        z3 = false;
                    }
                    if (gj3.B(longValue)) {
                        z4 = false;
                    }
                    bxb O0 = an3Var.getMessagesController().O0(Long.valueOf(-longValue));
                    if (O0 != null && !qe2.B(O0)) {
                        z4 = false;
                    }
                }
                if (an3Var.G3() && an3Var.N2()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList2 = an3Var.I2;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            if (((bw6) obj).b()) {
                                z = false;
                            }
                        }
                    }
                }
                ArrayList arrayList3 = an3Var.I2;
                if (arrayList3 != null && arrayList3.size() > 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                h16 K = h16.K(an3Var, view);
                if (z2) {
                    i = 2131745158;
                } else {
                    i = 2131745159;
                }
                K.l(2131232374, fj6.M0(i, null), new ck3(an3Var, (byte) 22), z);
                K.b(2131231518, fj6.M0(2131745106, null), new ck3(an3Var, (byte) 23), false);
                if (z3) {
                    i2 = 2131745037;
                } else {
                    i2 = 2131745388;
                }
                K.l(2131232092, fj6.M0(i2, null), new s9f(an3Var, z3, (byte) 15), z4);
                K.c0();
                return true;
            case 1:
                an3 an3Var2 = this.b;
                an3Var2.S4(an3Var2.N2, 104, true, true, null);
                return true;
            case 2:
                an3Var.M4(view);
                return true;
            default:
                an3Var.getContactsController().B();
                an3Var.n5();
                return true;
        }
    }
}
