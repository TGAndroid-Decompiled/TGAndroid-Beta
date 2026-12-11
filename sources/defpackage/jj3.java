package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jj3 implements View.OnLongClickListener {
    public final byte a;
    public final am3 b;

    public jj3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = am3Var.K2;
                if (am3Var.getParentActivity() == null) {
                    return false;
                }
                boolean z3 = !arrayList.isEmpty();
                boolean z4 = true;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long longValue = ((Long) arrayList.get(i3)).longValue();
                    if (z3 && longValue != am3Var.getUserConfig().e()) {
                        z3 = false;
                    }
                    if (fi3.B(longValue)) {
                        z4 = false;
                    }
                    TLRPC.Chat M0 = am3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (M0 != null && !ve2.B(M0)) {
                        z4 = false;
                    }
                }
                if (am3Var.z3() && am3Var.G2()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList2 = am3Var.F2;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            if (((vt6) obj).b()) {
                                z = false;
                            }
                        }
                    }
                }
                ArrayList arrayList3 = am3Var.F2;
                if (arrayList3 != null && arrayList3.size() > 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                uz5 K = uz5.K(am3Var, view);
                if (z2) {
                    i = 2131745285;
                } else {
                    i = 2131745286;
                }
                K.l(2131232369, jh6.M0(i, null), new aj3(am3Var, (byte) 22), z);
                K.b(2131231515, jh6.M0(2131745233, null), new aj3(am3Var, (byte) 23), false);
                if (z3) {
                    i2 = 2131745164;
                } else {
                    i2 = 2131745515;
                }
                K.l(2131232087, jh6.M0(i2, null), new cjc((byte) 15, am3Var, z3), z4);
                K.c0();
                return true;
            case 1:
                am3 am3Var2 = this.b;
                am3Var2.L4(am3Var2.K2, 104, true, true, null);
                return true;
            case 2:
                am3Var.F4(view);
                return true;
            default:
                am3Var.getContactsController().B();
                am3Var.g5();
                return true;
        }
    }
}
