package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
public final class sp7 implements yjf {
    public final byte a;
    public final rq7 b;

    public sp7(rq7 rq7Var, byte b) {
        this.a = b;
        this.b = rq7Var;
    }

    @Override
    public final void a(Object obj) {
        mq7 mq7Var;
        byte b = this.a;
        rq7 rq7Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue() && !rq7Var.h) {
                    pm.i3(new rp7(rq7Var, (byte) 4), 420L);
                    return;
                }
                return;
            case 1:
                if (((Boolean) obj).booleanValue() && !rq7Var.h) {
                    pm.i3(new rp7(rq7Var, (byte) 4), 420L);
                    rq7Var.y1(1, true);
                    return;
                }
                return;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = rq7Var.d;
                if (!rq7Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    rq7Var.g2(rq7Var.b[0]);
                    rq7Var.h2(true);
                    return;
                }
                return;
            case 3:
                rq7Var.u1((String) obj);
                return;
            case 4:
                rq7Var.getClass();
                Integer A = Utilities.A((String) obj);
                HashSet hashSet2 = rq7Var.o0;
                if (!hashSet2.remove(A)) {
                    hashSet2.add(A);
                }
                rq7Var.g2(rq7Var.b[1]);
                rq7Var.h2(true);
                return;
            case 5:
                fac facVar = (fac) obj;
                if (!rq7Var.h && (mq7Var = rq7Var.b[0].h) != null) {
                    for (int i = 0; i < mq7Var.getChildCount(); i++) {
                        View childAt = mq7Var.getChildAt(i);
                        if (childAt instanceof xb4) {
                            xb4 xb4Var = (xb4) childAt;
                            if (xb4Var.getMessage() != null && xb4Var.getMessage().k == facVar) {
                                xb4Var.D(true);
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                HashSet hashSet3 = rq7Var.x0;
                hashSet3.clear();
                hashSet3.addAll((HashSet) obj);
                rq7Var.g2(rq7Var.b[0]);
                rq7Var.h2(true);
                return;
        }
    }
}
