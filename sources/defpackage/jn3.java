package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jn3 implements View.OnLongClickListener {
    public final byte a;
    public final zp3 b;

    public jn3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = zp3Var.N2;
                if (zp3Var.getParentActivity() == null) {
                    return false;
                }
                boolean z3 = !arrayList.isEmpty();
                boolean z4 = true;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long longValue = ((Long) arrayList.get(i3)).longValue();
                    if (z3 && longValue != zp3Var.getUserConfig().e()) {
                        z3 = false;
                    }
                    if (dm3.B(longValue)) {
                        z4 = false;
                    }
                    TLRPC.Chat O0 = zp3Var.getMessagesController().O0(Long.valueOf(-longValue));
                    if (O0 != null && !yg2.B(O0)) {
                        z4 = false;
                    }
                }
                if (zp3Var.G3() && zp3Var.N2()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList2 = zp3Var.I2;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            if (((t17) obj).b()) {
                                z = false;
                            }
                        }
                    }
                }
                ArrayList arrayList3 = zp3Var.I2;
                if (arrayList3 != null && arrayList3.size() > 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y66 K = y66.K(zp3Var, view);
                if (z2) {
                    i = 2131745191;
                } else {
                    i = 2131745192;
                }
                K.l(2131232374, qo6.M0(i, null), new zm3(zp3Var, (byte) 22), z);
                K.b(2131231518, qo6.M0(2131745139, null), new zm3(zp3Var, (byte) 23), false);
                if (z3) {
                    i2 = 2131745070;
                } else {
                    i2 = 2131745421;
                }
                K.l(2131232092, qo6.M0(i2, null), new lfe((byte) 15, zp3Var, z3), z4);
                K.c0();
                return true;
            case 1:
                zp3 zp3Var2 = this.b;
                zp3Var2.S4(zp3Var2.N2, 104, true, true, null);
                return true;
            case 2:
                zp3Var.M4(view);
                return true;
            default:
                zp3Var.getContactsController().B();
                zp3Var.n5();
                return true;
        }
    }
}
