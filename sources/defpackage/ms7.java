package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class ms7 implements xmc {
    public final byte a;
    public final mt7 b;

    public ms7(mt7 mt7Var, byte b) {
        this.a = b;
        this.b = mt7Var;
    }

    @Override
    public final void a(Object obj) {
        ht7 ht7Var;
        byte b = this.a;
        mt7 mt7Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue() && !mt7Var.h) {
                    bm.g3(new ls7(mt7Var, (byte) 3), 420L);
                    return;
                }
                return;
            case 1:
                if (((Boolean) obj).booleanValue() && !mt7Var.h) {
                    bm.g3(new ls7(mt7Var, (byte) 3), 420L);
                    mt7Var.t1(1, true);
                    return;
                }
                return;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = mt7Var.d;
                if (!mt7Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    mt7Var.Z1(mt7Var.b[0]);
                    mt7Var.a2(true);
                    return;
                }
                return;
            case 3:
                mt7Var.p1((String) obj);
                return;
            case 4:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "HIDDEN_CHANNELS_LIMIT".equals(tL_error.text) && !mt7Var.h) {
                    zu2.u(null, 2131747948, m41.b0(mt7Var), 2131624012, 36);
                    return;
                }
                return;
            case 5:
                mt7Var.getClass();
                Integer z = Utilities.z((String) obj);
                HashSet hashSet2 = mt7Var.j0;
                if (!hashSet2.remove(z)) {
                    hashSet2.add(z);
                }
                mt7Var.Z1(mt7Var.b[1]);
                mt7Var.a2(true);
                return;
            case 6:
                TLRPC.Message message = (TLRPC.Message) obj;
                if (!mt7Var.h && (ht7Var = mt7Var.b[0].g) != null) {
                    for (int i = 0; i < ht7Var.getChildCount(); i++) {
                        View childAt = ht7Var.getChildAt(i);
                        if (childAt instanceof ed4) {
                            ed4 ed4Var = (ed4) childAt;
                            if (ed4Var.getMessage() != null && ed4Var.getMessage().k == message) {
                                ed4Var.D(true);
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                HashSet hashSet3 = mt7Var.r0;
                hashSet3.clear();
                hashSet3.addAll((HashSet) obj);
                mt7Var.Z1(mt7Var.b[0]);
                mt7Var.a2(true);
                return;
        }
    }
}
