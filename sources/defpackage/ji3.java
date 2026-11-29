package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ji3 implements View.OnLongClickListener {
    public final byte a;
    public final bl3 b;

    public ji3(bl3 bl3Var, byte b) {
        this.a = b;
        this.b = bl3Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        byte b = this.a;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = bl3Var.K2;
                if (bl3Var.getParentActivity() == null) {
                    return false;
                }
                boolean z3 = !arrayList.isEmpty();
                boolean z4 = true;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long longValue = ((Long) arrayList.get(i3)).longValue();
                    if (z3 && longValue != bl3Var.getUserConfig().e()) {
                        z3 = false;
                    }
                    if (fh3.B(longValue)) {
                        z4 = false;
                    }
                    TLRPC.Chat N0 = bl3Var.getMessagesController().N0(Long.valueOf(-longValue));
                    if (N0 != null && !de2.B(N0)) {
                        z4 = false;
                    }
                }
                if (bl3Var.z3() && bl3Var.G2()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList2 = bl3Var.F2;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            if (((lq6) obj).b()) {
                                z = false;
                            }
                        }
                    }
                }
                ArrayList arrayList3 = bl3Var.F2;
                if (arrayList3 != null && arrayList3.size() > 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                bw5 I = bw5.I(bl3Var, view);
                if (z2) {
                    i = 2131745331;
                } else {
                    i = 2131745332;
                }
                I.k(2131232365, nd6.M0(i, null), new ai3(bl3Var, (byte) 22), z);
                I.b(2131231513, nd6.M0(2131745279, null), new ai3(bl3Var, (byte) 23), false);
                if (z3) {
                    i2 = 2131745210;
                } else {
                    i2 = 2131745555;
                }
                I.k(2131232083, nd6.M0(i2, null), new zdc((byte) 15, bl3Var, z3), z4);
                I.a0();
                return true;
            case 1:
                bl3 bl3Var2 = this.b;
                bl3Var2.K4(bl3Var2.K2, 104, true, true, null);
                return true;
            case 2:
                bl3Var.E4(view);
                return true;
            default:
                bl3Var.getContactsController().B();
                bl3Var.f5();
                return true;
        }
    }
}
