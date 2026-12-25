package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class pz7 implements cxc {
    public final byte a;
    public final o08 b;

    public pz7(o08 o08Var, byte b) {
        this.a = b;
        this.b = o08Var;
    }

    @Override
    public final void a(Object obj) {
        j08 j08Var;
        byte b = this.a;
        o08 o08Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue() && !o08Var.h) {
                    cn.h3(new oz7(o08Var, (byte) 4), 420L);
                    return;
                }
                return;
            case 1:
                if (((Boolean) obj).booleanValue() && !o08Var.h) {
                    cn.h3(new oz7(o08Var, (byte) 4), 420L);
                    o08Var.y1(1, true);
                    return;
                }
                return;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = o08Var.d;
                if (!o08Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    o08Var.g2(o08Var.b[0]);
                    o08Var.h2(true);
                    return;
                }
                return;
            case 3:
                o08Var.u1((String) obj);
                return;
            case 4:
                o08Var.getClass();
                Integer z = Utilities.z((String) obj);
                HashSet hashSet2 = o08Var.o0;
                if (!hashSet2.remove(z)) {
                    hashSet2.add(z);
                }
                o08Var.g2(o08Var.b[1]);
                o08Var.h2(true);
                return;
            case 5:
                TLRPC.Message message = (TLRPC.Message) obj;
                if (!o08Var.h && (j08Var = o08Var.b[0].h) != null) {
                    for (int i = 0; i < j08Var.getChildCount(); i++) {
                        View childAt = j08Var.getChildAt(i);
                        if (childAt instanceof vh4) {
                            vh4 vh4Var = (vh4) childAt;
                            if (vh4Var.getMessage() != null && vh4Var.getMessage().k == message) {
                                vh4Var.D(true);
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                HashSet hashSet3 = o08Var.w0;
                hashSet3.clear();
                hashSet3.addAll((HashSet) obj);
                o08Var.g2(o08Var.b[0]);
                o08Var.h2(true);
                return;
        }
    }
}
