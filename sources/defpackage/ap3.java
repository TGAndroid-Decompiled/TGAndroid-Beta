package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;
public final class ap3 implements Handler.Callback {
    public final byte a;
    public final Object b;

    public ap3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ep3) obj).handleMessage(message);
                return true;
            case 1:
                h96 h96Var = (h96) obj;
                f96 f96Var = h96Var.c;
                f96Var.getClass();
                Iterator it = h96Var.d.iterator();
                while (it.hasNext()) {
                    g96 g96Var = (g96) it.next();
                    if (!g96Var.d && g96Var.c) {
                        hl4 f = g96Var.b.f();
                        g96Var.b = new o31();
                        g96Var.c = false;
                        f96Var.b(g96Var.a, f);
                    }
                    njb njbVar = h96Var.b;
                    njbVar.getClass();
                    if (njbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                q90 q90Var = (q90) obj;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return false;
                            }
                            ((ogb) q90Var.j).a();
                        } else {
                            ((ngb) q90Var.i).a();
                        }
                    } else {
                        ((mgb) q90Var.h).a();
                    }
                } else {
                    ((lgb) q90Var.g).a();
                }
                return true;
        }
    }
}
