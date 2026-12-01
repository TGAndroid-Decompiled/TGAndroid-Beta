package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gi3 implements View.OnLongClickListener {
    public final byte a;
    public final yk3 b;

    public gi3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = yk3Var.K2;
                if (yk3Var.getParentActivity() == null) {
                    return false;
                }
                boolean z3 = !arrayList.isEmpty();
                boolean z4 = true;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long longValue = ((Long) arrayList.get(i3)).longValue();
                    if (z3 && longValue != yk3Var.getUserConfig().e()) {
                        z3 = false;
                    }
                    if (bh3.B(longValue)) {
                        z4 = false;
                    }
                    TLRPC.Chat M0 = yk3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (M0 != null && !ae2.B(M0)) {
                        z4 = false;
                    }
                }
                if (yk3Var.z3() && yk3Var.G2()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList2 = yk3Var.F2;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            if (((rr6) obj).b()) {
                                z = false;
                            }
                        }
                    }
                }
                ArrayList arrayList3 = yk3Var.F2;
                if (arrayList3 != null && arrayList3.size() > 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                hx5 K = hx5.K(yk3Var, view);
                if (z2) {
                    i = 2131745353;
                } else {
                    i = 2131745354;
                }
                K.l(2131232367, ue6.M0(i, null), new wh3(yk3Var, (byte) 22), z);
                K.b(2131231515, ue6.M0(2131745301, null), new wh3(yk3Var, (byte) 23), false);
                if (z3) {
                    i2 = 2131745232;
                } else {
                    i2 = 2131745577;
                }
                K.l(2131232085, ue6.M0(i2, null), new cgc((byte) 15, yk3Var, z3), z4);
                K.c0();
                return true;
            case 1:
                yk3 yk3Var2 = this.b;
                yk3Var2.K4(yk3Var2.K2, 104, true, true, null);
                return true;
            case 2:
                yk3Var.E4(view);
                return true;
            default:
                yk3Var.getContactsController().B();
                yk3Var.f5();
                return true;
        }
    }
}
