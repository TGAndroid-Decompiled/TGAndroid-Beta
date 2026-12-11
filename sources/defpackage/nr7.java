package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class nr7 implements xkc {
    public final byte a;
    public final ms7 b;

    public nr7(ms7 ms7Var, byte b) {
        this.a = b;
        this.b = ms7Var;
    }

    @Override
    public final void a(Object obj) {
        hs7 hs7Var;
        byte b = this.a;
        ms7 ms7Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue() && !ms7Var.h) {
                    am.g3(new mr7(ms7Var, (byte) 3), 420L);
                    return;
                }
                return;
            case 1:
                if (((Boolean) obj).booleanValue() && !ms7Var.h) {
                    am.g3(new mr7(ms7Var, (byte) 3), 420L);
                    ms7Var.u1(1, true);
                    return;
                }
                return;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = ms7Var.d;
                if (!ms7Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    ms7Var.a2(ms7Var.b[0]);
                    ms7Var.b2(true);
                    return;
                }
                return;
            case 3:
                ms7Var.q1((String) obj);
                return;
            case 4:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "HIDDEN_CHANNELS_LIMIT".equals(tL_error.text) && !ms7Var.h) {
                    ku2.u(null, 2131747964, m41.b0(ms7Var), 2131624012, 36);
                    return;
                }
                return;
            case 5:
                ms7Var.getClass();
                Integer z = Utilities.z((String) obj);
                HashSet hashSet2 = ms7Var.j0;
                if (!hashSet2.remove(z)) {
                    hashSet2.add(z);
                }
                ms7Var.a2(ms7Var.b[1]);
                ms7Var.b2(true);
                return;
            case 6:
                TLRPC.Message message = (TLRPC.Message) obj;
                if (!ms7Var.h && (hs7Var = ms7Var.b[0].g) != null) {
                    for (int i = 0; i < hs7Var.getChildCount(); i++) {
                        View childAt = hs7Var.getChildAt(i);
                        if (childAt instanceof oc4) {
                            oc4 oc4Var = (oc4) childAt;
                            if (oc4Var.getMessage() != null && oc4Var.getMessage().k == message) {
                                oc4Var.D(true);
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                HashSet hashSet3 = ms7Var.r0;
                hashSet3.clear();
                hashSet3.addAll((HashSet) obj);
                ms7Var.a2(ms7Var.b[0]);
                ms7Var.b2(true);
                return;
        }
    }
}
