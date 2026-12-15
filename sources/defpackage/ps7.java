package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class ps7 implements cnc {
    public final byte a;
    public final pt7 b;

    public ps7(pt7 pt7Var, byte b) {
        this.a = b;
        this.b = pt7Var;
    }

    @Override
    public final void a(Object obj) {
        kt7 kt7Var;
        byte b = this.a;
        pt7 pt7Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue() && !pt7Var.h) {
                    bm.g3(new os7(pt7Var, (byte) 3), 420L);
                    return;
                }
                return;
            case 1:
                if (((Boolean) obj).booleanValue() && !pt7Var.h) {
                    bm.g3(new os7(pt7Var, (byte) 3), 420L);
                    pt7Var.t1(1, true);
                    return;
                }
                return;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = pt7Var.d;
                if (!pt7Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    pt7Var.Z1(pt7Var.b[0]);
                    pt7Var.a2(true);
                    return;
                }
                return;
            case 3:
                pt7Var.p1((String) obj);
                return;
            case 4:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "HIDDEN_CHANNELS_LIMIT".equals(tL_error.text) && !pt7Var.h) {
                    zu2.u(null, 2131747948, m41.b0(pt7Var), 2131624012, 36);
                    return;
                }
                return;
            case 5:
                pt7Var.getClass();
                Integer z = Utilities.z((String) obj);
                HashSet hashSet2 = pt7Var.j0;
                if (!hashSet2.remove(z)) {
                    hashSet2.add(z);
                }
                pt7Var.Z1(pt7Var.b[1]);
                pt7Var.a2(true);
                return;
            case 6:
                TLRPC.Message message = (TLRPC.Message) obj;
                if (!pt7Var.h && (kt7Var = pt7Var.b[0].g) != null) {
                    for (int i = 0; i < kt7Var.getChildCount(); i++) {
                        View childAt = kt7Var.getChildAt(i);
                        if (childAt instanceof fd4) {
                            fd4 fd4Var = (fd4) childAt;
                            if (fd4Var.getMessage() != null && fd4Var.getMessage().k == message) {
                                fd4Var.D(true);
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                HashSet hashSet3 = pt7Var.r0;
                hashSet3.clear();
                hashSet3.addAll((HashSet) obj);
                pt7Var.Z1(pt7Var.b[0]);
                pt7Var.a2(true);
                return;
        }
    }
}
