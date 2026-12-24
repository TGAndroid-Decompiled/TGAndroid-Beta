package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qn3 implements View.OnLongClickListener {
    public final byte a;
    public final gq3 b;

    public qn3(gq3 gq3Var, byte b) {
        this.a = b;
        this.b = gq3Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        byte b = this.a;
        gq3 gq3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = gq3Var.N2;
                if (gq3Var.getParentActivity() == null) {
                    return false;
                }
                boolean z3 = !arrayList.isEmpty();
                boolean z4 = true;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long longValue = ((Long) arrayList.get(i3)).longValue();
                    if (z3 && longValue != gq3Var.getUserConfig().e()) {
                        z3 = false;
                    }
                    if (km3.B(longValue)) {
                        z4 = false;
                    }
                    TLRPC.Chat N0 = gq3Var.getMessagesController().N0(Long.valueOf(-longValue));
                    if (N0 != null && !hh2.B(N0)) {
                        z4 = false;
                    }
                }
                if (gq3Var.G3() && gq3Var.N2()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList2 = gq3Var.I2;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            if (((a27) obj).b()) {
                                z = false;
                            }
                        }
                    }
                }
                ArrayList arrayList3 = gq3Var.I2;
                if (arrayList3 != null && arrayList3.size() > 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                g76 K = g76.K(gq3Var, view);
                if (z2) {
                    i = 2131745188;
                } else {
                    i = 2131745189;
                }
                K.l(2131232374, xo6.M0(i, null), new gn3(gq3Var, (byte) 22), z);
                K.b(2131231518, xo6.M0(2131745136, null), new gn3(gq3Var, (byte) 23), false);
                if (z3) {
                    i2 = 2131745067;
                } else {
                    i2 = 2131745418;
                }
                K.l(2131232092, xo6.M0(i2, null), new gwc((byte) 15, gq3Var, z3), z4);
                K.c0();
                return true;
            case 1:
                gq3 gq3Var2 = this.b;
                gq3Var2.S4(gq3Var2.N2, 104, true, true, null);
                return true;
            case 2:
                gq3Var.M4(view);
                return true;
            default:
                gq3Var.getContactsController().B();
                gq3Var.n5();
                return true;
        }
    }
}
