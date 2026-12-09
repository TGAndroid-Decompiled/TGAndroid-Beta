package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class as7 implements glc {
    public final byte a;
    public final zs7 b;

    public as7(zs7 zs7Var, byte b) {
        this.a = b;
        this.b = zs7Var;
    }

    @Override
    public final void a(Object obj) {
        us7 us7Var;
        byte b = this.a;
        zs7 zs7Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue() && !zs7Var.h) {
                    bm.g3(new zr7(zs7Var, (byte) 3), 420L);
                    return;
                }
                return;
            case 1:
                if (((Boolean) obj).booleanValue() && !zs7Var.h) {
                    bm.g3(new zr7(zs7Var, (byte) 3), 420L);
                    zs7Var.s1(1, true);
                    return;
                }
                return;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = zs7Var.d;
                if (!zs7Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    zs7Var.Y1(zs7Var.b[0]);
                    zs7Var.Z1(true);
                    return;
                }
                return;
            case 3:
                zs7Var.o1((String) obj);
                return;
            case 4:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "HIDDEN_CHANNELS_LIMIT".equals(tL_error.text) && !zs7Var.h) {
                    lu2.u(null, 2131747972, m41.b0(zs7Var), 2131624012, 36);
                    return;
                }
                return;
            case 5:
                zs7Var.getClass();
                Integer z = Utilities.z((String) obj);
                HashSet hashSet2 = zs7Var.j0;
                if (!hashSet2.remove(z)) {
                    hashSet2.add(z);
                }
                zs7Var.Y1(zs7Var.b[1]);
                zs7Var.Z1(true);
                return;
            case 6:
                TLRPC.Message message = (TLRPC.Message) obj;
                if (!zs7Var.h && (us7Var = zs7Var.b[0].g) != null) {
                    for (int i = 0; i < us7Var.getChildCount(); i++) {
                        View childAt = us7Var.getChildAt(i);
                        if (childAt instanceof qc4) {
                            qc4 qc4Var = (qc4) childAt;
                            if (qc4Var.getMessage() != null && qc4Var.getMessage().k == message) {
                                qc4Var.D(true);
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                HashSet hashSet3 = zs7Var.r0;
                hashSet3.clear();
                hashSet3.addAll((HashSet) obj);
                zs7Var.Y1(zs7Var.b[0]);
                zs7Var.Z1(true);
                return;
        }
    }
}
