package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class sq7 implements mkc {
    public final byte a;
    public final rr7 b;

    public sq7(rr7 rr7Var, byte b) {
        this.a = b;
        this.b = rr7Var;
    }

    @Override
    public final void a(Object obj) {
        mr7 mr7Var;
        byte b = this.a;
        rr7 rr7Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue() && !rr7Var.h) {
                    ul.f3(new rq7(rr7Var, (byte) 5), 420L);
                    return;
                }
                return;
            case 1:
                if (((Boolean) obj).booleanValue() && !rr7Var.h) {
                    ul.f3(new rq7(rr7Var, (byte) 5), 420L);
                    rr7Var.q1(1, true);
                    return;
                }
                return;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = rr7Var.d;
                if (!rr7Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    rr7Var.V1(rr7Var.b[0]);
                    rr7Var.W1(true);
                    return;
                }
                return;
            case 3:
                rr7Var.m1((String) obj);
                return;
            case 4:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "HIDDEN_CHANNELS_LIMIT".equals(tL_error.text) && !rr7Var.h) {
                    gu2.u(null, 2131747981, h41.b0(rr7Var), 2131624012, 36);
                    return;
                }
                return;
            case 5:
                rr7Var.getClass();
                Integer z = Utilities.z((String) obj);
                HashSet hashSet2 = rr7Var.j0;
                if (!hashSet2.remove(z)) {
                    hashSet2.add(z);
                }
                rr7Var.V1(rr7Var.b[1]);
                rr7Var.W1(true);
                return;
            case 6:
                TLRPC.Message message = (TLRPC.Message) obj;
                if (!rr7Var.h && (mr7Var = rr7Var.b[0].g) != null) {
                    for (int i = 0; i < mr7Var.getChildCount(); i++) {
                        View childAt = mr7Var.getChildAt(i);
                        if (childAt instanceof mc4) {
                            mc4 mc4Var = (mc4) childAt;
                            if (mc4Var.getMessage() != null && mc4Var.getMessage().k == message) {
                                mc4Var.D(true);
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                HashSet hashSet3 = rr7Var.r0;
                hashSet3.clear();
                hashSet3.addAll((HashSet) obj);
                rr7Var.V1(rr7Var.b[0]);
                rr7Var.W1(true);
                return;
        }
    }
}
