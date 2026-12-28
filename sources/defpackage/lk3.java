package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class lk3 implements View.OnLongClickListener {
    public final byte a;
    public final zm3 b;

    public lk3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        byte b = this.a;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = zm3Var.N2;
                if (zm3Var.getParentActivity() == null) {
                    return false;
                }
                boolean z3 = !arrayList.isEmpty();
                boolean z4 = true;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long longValue = ((Long) arrayList.get(i3)).longValue();
                    if (z3 && longValue != zm3Var.getUserConfig().e()) {
                        z3 = false;
                    }
                    if (fj3.B(longValue)) {
                        z4 = false;
                    }
                    tub O0 = zm3Var.getMessagesController().O0(Long.valueOf(-longValue));
                    if (O0 != null && !pe2.B(O0)) {
                        z4 = false;
                    }
                }
                if (zm3Var.G3() && zm3Var.N2()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList2 = zm3Var.I2;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            if (((uu6) obj).b()) {
                                z = false;
                            }
                        }
                    }
                }
                ArrayList arrayList3 = zm3Var.I2;
                if (arrayList3 != null && arrayList3.size() > 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                g16 K = g16.K(zm3Var, view);
                if (z2) {
                    i = 2131745191;
                } else {
                    i = 2131745192;
                }
                K.l(2131232374, ki6.M0(i, null), new bk3(zm3Var, (byte) 22), z);
                K.b(2131231518, ki6.M0(2131745139, null), new bk3(zm3Var, (byte) 23), false);
                if (z3) {
                    i2 = 2131745070;
                } else {
                    i2 = 2131745421;
                }
                K.l(2131232092, ki6.M0(i2, null), new a6f(zm3Var, z3, (byte) 15), z4);
                K.c0();
                return true;
            case 1:
                zm3 zm3Var2 = this.b;
                zm3Var2.S4(zm3Var2.N2, 104, true, true, null);
                return true;
            case 2:
                zm3Var.M4(view);
                return true;
            default:
                zm3Var.getContactsController().B();
                zm3Var.n5();
                return true;
        }
    }
}
