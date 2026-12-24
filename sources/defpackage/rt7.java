package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class rt7 implements cqc {
    public final byte a;
    public final su7 b;

    public rt7(su7 su7Var, byte b) {
        this.a = b;
        this.b = su7Var;
    }

    @Override
    public final void a(Object obj) {
        nu7 nu7Var;
        byte b = this.a;
        su7 su7Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue() && !su7Var.h) {
                    bm.h3(new qt7(su7Var, (byte) 4), 420L);
                    return;
                }
                return;
            case 1:
                if (((Boolean) obj).booleanValue() && !su7Var.h) {
                    bm.h3(new qt7(su7Var, (byte) 4), 420L);
                    su7Var.r1(1, true);
                    return;
                }
                return;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = su7Var.d;
                if (!su7Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    su7Var.Z1(su7Var.b[0]);
                    su7Var.a2(true);
                    return;
                }
                return;
            case 3:
                su7Var.n1((String) obj);
                return;
            case 4:
                su7Var.getClass();
                Integer z = Utilities.z((String) obj);
                HashSet hashSet2 = su7Var.l0;
                if (!hashSet2.remove(z)) {
                    hashSet2.add(z);
                }
                su7Var.Z1(su7Var.b[1]);
                su7Var.a2(true);
                return;
            case 5:
                TLRPC.Message message = (TLRPC.Message) obj;
                if (!su7Var.h && (nu7Var = su7Var.b[0].h) != null) {
                    for (int i = 0; i < nu7Var.getChildCount(); i++) {
                        View childAt = nu7Var.getChildAt(i);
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
                HashSet hashSet3 = su7Var.t0;
                hashSet3.clear();
                hashSet3.addAll((HashSet) obj);
                su7Var.Z1(su7Var.b[0]);
                su7Var.a2(true);
                return;
        }
    }
}
