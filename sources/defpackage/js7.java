package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class js7 implements qmc {
    public final byte a;
    public final jt7 b;

    public js7(jt7 jt7Var, byte b) {
        this.a = b;
        this.b = jt7Var;
    }

    @Override
    public final void a(Object obj) {
        et7 et7Var;
        byte b = this.a;
        jt7 jt7Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue() && !jt7Var.h) {
                    bm.g3(new is7(jt7Var, (byte) 3), 420L);
                    return;
                }
                return;
            case 1:
                if (((Boolean) obj).booleanValue() && !jt7Var.h) {
                    bm.g3(new is7(jt7Var, (byte) 3), 420L);
                    jt7Var.t1(1, true);
                    return;
                }
                return;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = jt7Var.d;
                if (!jt7Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    jt7Var.Z1(jt7Var.b[0]);
                    jt7Var.a2(true);
                    return;
                }
                return;
            case 3:
                jt7Var.p1((String) obj);
                return;
            case 4:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "HIDDEN_CHANNELS_LIMIT".equals(tL_error.text) && !jt7Var.h) {
                    zu2.u(null, 2131747948, m41.b0(jt7Var), 2131624012, 36);
                    return;
                }
                return;
            case 5:
                jt7Var.getClass();
                Integer z = Utilities.z((String) obj);
                HashSet hashSet2 = jt7Var.j0;
                if (!hashSet2.remove(z)) {
                    hashSet2.add(z);
                }
                jt7Var.Z1(jt7Var.b[1]);
                jt7Var.a2(true);
                return;
            case 6:
                TLRPC.Message message = (TLRPC.Message) obj;
                if (!jt7Var.h && (et7Var = jt7Var.b[0].g) != null) {
                    for (int i = 0; i < et7Var.getChildCount(); i++) {
                        View childAt = et7Var.getChildAt(i);
                        if (childAt instanceof cd4) {
                            cd4 cd4Var = (cd4) childAt;
                            if (cd4Var.getMessage() != null && cd4Var.getMessage().k == message) {
                                cd4Var.D(true);
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                HashSet hashSet3 = jt7Var.r0;
                hashSet3.clear();
                hashSet3.addAll((HashSet) obj);
                jt7Var.Z1(jt7Var.b[0]);
                jt7Var.a2(true);
                return;
        }
    }
}
