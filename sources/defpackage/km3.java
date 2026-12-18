package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class km3 implements View.OnLongClickListener {
    public final byte a;
    public final bp3 b;

    public km3(bp3 bp3Var, byte b) {
        this.a = b;
        this.b = bp3Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        byte b = this.a;
        bp3 bp3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = bp3Var.N2;
                if (bp3Var.getParentActivity() == null) {
                    return false;
                }
                boolean z3 = !arrayList.isEmpty();
                boolean z4 = true;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long longValue = ((Long) arrayList.get(i3)).longValue();
                    if (z3 && longValue != bp3Var.getUserConfig().e()) {
                        z3 = false;
                    }
                    if (gl3.B(longValue)) {
                        z4 = false;
                    }
                    TLRPC.Chat M0 = bp3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (M0 != null && !dg2.B(M0)) {
                        z4 = false;
                    }
                }
                if (bp3Var.G3() && bp3Var.N2()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList2 = bp3Var.I2;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            if (((p07) obj).b()) {
                                z = false;
                            }
                        }
                    }
                }
                ArrayList arrayList3 = bp3Var.I2;
                if (arrayList3 != null && arrayList3.size() > 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y56 K = y56.K(bp3Var, view);
                if (z2) {
                    i = 2131745233;
                } else {
                    i = 2131745234;
                }
                K.l(2131232373, on6.M0(i, null), new bm3(bp3Var, (byte) 22), z);
                K.b(2131231517, on6.M0(2131745181, null), new bm3(bp3Var, (byte) 23), false);
                if (z3) {
                    i2 = 2131745112;
                } else {
                    i2 = 2131745463;
                }
                K.l(2131232091, on6.M0(i2, null), new ytc((byte) 15, bp3Var, z3), z4);
                K.c0();
                return true;
            case 1:
                bp3 bp3Var2 = this.b;
                bp3Var2.S4(bp3Var2.N2, 104, true, true, null);
                return true;
            case 2:
                bp3Var.M4(view);
                return true;
            default:
                bp3Var.getContactsController().B();
                bp3Var.n5();
                return true;
        }
    }
}
