package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class kh3 implements View.OnLongClickListener {
    public final byte a;
    public final dk3 b;

    public kh3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = dk3Var.K2;
                if (dk3Var.getParentActivity() == null) {
                    return false;
                }
                boolean z3 = !arrayList.isEmpty();
                boolean z4 = true;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long longValue = ((Long) arrayList.get(i3)).longValue();
                    if (z3 && longValue != dk3Var.getUserConfig().e()) {
                        z3 = false;
                    }
                    if (fg3.B(longValue)) {
                        z4 = false;
                    }
                    TLRPC.Chat M0 = dk3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (M0 != null && !fd2.B(M0)) {
                        z4 = false;
                    }
                }
                if (dk3Var.y3() && dk3Var.F2()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList2 = dk3Var.F2;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            if (((rp6) obj).b()) {
                                z = false;
                            }
                        }
                    }
                }
                ArrayList arrayList3 = dk3Var.F2;
                if (arrayList3 != null && arrayList3.size() > 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                gv5 K = gv5.K(dk3Var, view);
                if (z2) {
                    i = 2131745355;
                } else {
                    i = 2131745356;
                }
                K.l(2131232367, sc6.M0(i, null), new ah3(dk3Var, (byte) 22), z);
                K.b(2131231515, sc6.M0(2131745303, null), new ah3(dk3Var, (byte) 23), false);
                if (z3) {
                    i2 = 2131745234;
                } else {
                    i2 = 2131745579;
                }
                K.l(2131232085, sc6.M0(i2, null), new odc((byte) 15, dk3Var, z3), z4);
                K.c0();
                return true;
            case 1:
                dk3 dk3Var2 = this.b;
                dk3Var2.J4(dk3Var2.K2, 104, true, true, null);
                return true;
            case 2:
                dk3Var.D4(view);
                return true;
            default:
                dk3Var.getContactsController().B();
                dk3Var.e5();
                return true;
        }
    }
}
