package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class aj3 implements View.OnLongClickListener {
    public final byte a;
    public final sl3 b;

    public aj3(sl3 sl3Var, byte b) {
        this.a = b;
        this.b = sl3Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        byte b = this.a;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = sl3Var.K2;
                if (sl3Var.getParentActivity() == null) {
                    return false;
                }
                boolean z3 = !arrayList.isEmpty();
                boolean z4 = true;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long longValue = ((Long) arrayList.get(i3)).longValue();
                    if (z3 && longValue != sl3Var.getUserConfig().e()) {
                        z3 = false;
                    }
                    if (vh3.B(longValue)) {
                        z4 = false;
                    }
                    TLRPC.Chat M0 = sl3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (M0 != null && !oe2.B(M0)) {
                        z4 = false;
                    }
                }
                if (sl3Var.z3() && sl3Var.G2()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList2 = sl3Var.F2;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            if (((ms6) obj).b()) {
                                z = false;
                            }
                        }
                    }
                }
                ArrayList arrayList3 = sl3Var.F2;
                if (arrayList3 != null && arrayList3.size() > 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                dy5 K = dy5.K(sl3Var, view);
                if (z2) {
                    i = 2131745347;
                } else {
                    i = 2131745348;
                }
                K.l(2131232367, qf6.M0(i, null), new qi3(sl3Var, (byte) 22), z);
                K.b(2131231515, qf6.M0(2131745295, null), new qi3(sl3Var, (byte) 23), false);
                if (z3) {
                    i2 = 2131745226;
                } else {
                    i2 = 2131745571;
                }
                K.l(2131232085, qf6.M0(i2, null), new xgc((byte) 15, sl3Var, z3), z4);
                K.c0();
                return true;
            case 1:
                sl3 sl3Var2 = this.b;
                sl3Var2.K4(sl3Var2.K2, 104, true, true, null);
                return true;
            case 2:
                sl3Var.E4(view);
                return true;
            default:
                sl3Var.getContactsController().B();
                sl3Var.f5();
                return true;
        }
    }
}
