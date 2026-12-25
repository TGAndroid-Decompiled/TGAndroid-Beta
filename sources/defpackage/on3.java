package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class on3 implements View.OnLongClickListener {
    public final byte a;
    public final eq3 b;

    public on3(eq3 eq3Var, byte b) {
        this.a = b;
        this.b = eq3Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        byte b = this.a;
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = eq3Var.N2;
                if (eq3Var.getParentActivity() == null) {
                    return false;
                }
                boolean z3 = !arrayList.isEmpty();
                boolean z4 = true;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long longValue = ((Long) arrayList.get(i3)).longValue();
                    if (z3 && longValue != eq3Var.getUserConfig().e()) {
                        z3 = false;
                    }
                    if (im3.B(longValue)) {
                        z4 = false;
                    }
                    TLRPC.Chat O0 = eq3Var.getMessagesController().O0(Long.valueOf(-longValue));
                    if (O0 != null && !fh2.B(O0)) {
                        z4 = false;
                    }
                }
                if (eq3Var.G3() && eq3Var.N2()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList2 = eq3Var.I2;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            if (((l17) obj).b()) {
                                z = false;
                            }
                        }
                    }
                }
                ArrayList arrayList3 = eq3Var.I2;
                if (arrayList3 != null && arrayList3.size() > 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                d76 K = d76.K(eq3Var, view);
                if (z2) {
                    i = 2131745191;
                } else {
                    i = 2131745192;
                }
                K.l(2131232374, uo6.M0(i, null), new en3(eq3Var, (byte) 22), z);
                K.b(2131231518, uo6.M0(2131745139, null), new en3(eq3Var, (byte) 23), false);
                if (z3) {
                    i2 = 2131745070;
                } else {
                    i2 = 2131745421;
                }
                K.l(2131232092, uo6.M0(i2, null), new xuc((byte) 15, eq3Var, z3), z4);
                K.c0();
                return true;
            case 1:
                eq3 eq3Var2 = this.b;
                eq3Var2.S4(eq3Var2.N2, 104, true, true, null);
                return true;
            case 2:
                eq3Var.M4(view);
                return true;
            default:
                eq3Var.getContactsController().B();
                eq3Var.n5();
                return true;
        }
    }
}
