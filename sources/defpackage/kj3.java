package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class kj3 implements View.OnLongClickListener {
    public final byte a;
    public final bm3 b;

    public kj3(bm3 bm3Var, byte b) {
        this.a = b;
        this.b = bm3Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        byte b = this.a;
        bm3 bm3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = bm3Var.K2;
                if (bm3Var.getParentActivity() == null) {
                    return false;
                }
                boolean z3 = !arrayList.isEmpty();
                boolean z4 = true;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long longValue = ((Long) arrayList.get(i3)).longValue();
                    if (z3 && longValue != bm3Var.getUserConfig().e()) {
                        z3 = false;
                    }
                    if (gi3.B(longValue)) {
                        z4 = false;
                    }
                    TLRPC.Chat M0 = bm3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (M0 != null && !we2.B(M0)) {
                        z4 = false;
                    }
                }
                if (bm3Var.y3() && bm3Var.F2()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList2 = bm3Var.F2;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            if (((hu6) obj).b()) {
                                z = false;
                            }
                        }
                    }
                }
                ArrayList arrayList3 = bm3Var.F2;
                if (arrayList3 != null && arrayList3.size() > 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                wz5 K = wz5.K(bm3Var, view);
                if (z2) {
                    i = 2131745299;
                } else {
                    i = 2131745300;
                }
                K.l(2131232369, kh6.M0(i, null), new bj3(bm3Var, (byte) 22), z);
                K.b(2131231515, kh6.M0(2131745247, null), new bj3(bm3Var, (byte) 23), false);
                if (z3) {
                    i2 = 2131745178;
                } else {
                    i2 = 2131745523;
                }
                K.l(2131232087, kh6.M0(i2, null), new mjc((byte) 15, bm3Var, z3), z4);
                K.c0();
                return true;
            case 1:
                bm3 bm3Var2 = this.b;
                bm3Var2.K4(bm3Var2.K2, 104, true, true, null);
                return true;
            case 2:
                bm3Var.E4(view);
                return true;
            default:
                bm3Var.getContactsController().B();
                bm3Var.f5();
                return true;
        }
    }
}
