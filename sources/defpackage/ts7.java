package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class ts7 implements d8f {
    public final byte a;
    public final st7 b;

    public ts7(st7 st7Var, byte b) {
        this.a = b;
        this.b = st7Var;
    }

    @Override
    public final void a(Object obj) {
        nt7 nt7Var;
        byte b = this.a;
        st7 st7Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue() && !st7Var.h) {
                    nm.i3(new ss7(st7Var, (byte) 4), 420L);
                    return;
                }
                return;
            case 1:
                if (((Boolean) obj).booleanValue() && !st7Var.h) {
                    nm.i3(new ss7(st7Var, (byte) 4), 420L);
                    st7Var.y1(1, true);
                    return;
                }
                return;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = st7Var.d;
                if (!st7Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    st7Var.g2(st7Var.b[0]);
                    st7Var.h2(true);
                    return;
                }
                return;
            case 3:
                st7Var.u1((String) obj);
                return;
            case 4:
                st7Var.getClass();
                Integer A = Utilities.A((String) obj);
                HashSet hashSet2 = st7Var.o0;
                if (!hashSet2.remove(A)) {
                    hashSet2.add(A);
                }
                st7Var.g2(st7Var.b[1]);
                st7Var.h2(true);
                return;
            case 5:
                TLRPC.Message message = (TLRPC.Message) obj;
                if (!st7Var.h && (nt7Var = st7Var.b[0].h) != null) {
                    for (int i = 0; i < nt7Var.getChildCount(); i++) {
                        View childAt = nt7Var.getChildAt(i);
                        if (childAt instanceof xd4) {
                            xd4 xd4Var = (xd4) childAt;
                            if (xd4Var.getMessage() != null && xd4Var.getMessage().k == message) {
                                xd4Var.D(true);
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                HashSet hashSet3 = st7Var.x0;
                hashSet3.clear();
                hashSet3.addAll((HashSet) obj);
                st7Var.g2(st7Var.b[0]);
                st7Var.h2(true);
                return;
        }
    }
}
