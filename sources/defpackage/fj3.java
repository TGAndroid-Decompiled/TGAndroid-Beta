package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fj3 implements View.OnLongClickListener {
    public final byte a;
    public final xl3 b;

    public fj3(xl3 xl3Var, byte b) {
        this.a = b;
        this.b = xl3Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        byte b = this.a;
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = xl3Var.K2;
                if (xl3Var.getParentActivity() == null) {
                    return false;
                }
                boolean z3 = !arrayList.isEmpty();
                boolean z4 = true;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long longValue = ((Long) arrayList.get(i3)).longValue();
                    if (z3 && longValue != xl3Var.getUserConfig().e()) {
                        z3 = false;
                    }
                    if (ai3.B(longValue)) {
                        z4 = false;
                    }
                    TLRPC.Chat M0 = xl3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (M0 != null && !se2.B(M0)) {
                        z4 = false;
                    }
                }
                if (xl3Var.y3() && xl3Var.F2()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList2 = xl3Var.F2;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            if (((ct6) obj).b()) {
                                z = false;
                            }
                        }
                    }
                }
                ArrayList arrayList3 = xl3Var.F2;
                if (arrayList3 != null && arrayList3.size() > 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sy5 K = sy5.K(xl3Var, view);
                if (z2) {
                    i = 2131745308;
                } else {
                    i = 2131745309;
                }
                K.l(2131232367, fg6.M0(i, null), new vi3(xl3Var, (byte) 22), z);
                K.b(2131231515, fg6.M0(2131745256, null), new vi3(xl3Var, (byte) 23), false);
                if (z3) {
                    i2 = 2131745187;
                } else {
                    i2 = 2131745532;
                }
                K.l(2131232085, fg6.M0(i2, null), new tic((byte) 15, xl3Var, z3), z4);
                K.c0();
                return true;
            case 1:
                xl3 xl3Var2 = this.b;
                xl3Var2.K4(xl3Var2.K2, 104, true, true, null);
                return true;
            case 2:
                xl3Var.E4(view);
                return true;
            default:
                xl3Var.getContactsController().B();
                xl3Var.f5();
                return true;
        }
    }
}
