package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;
public final class ar3 implements Handler.Callback {
    public final byte a;
    public final Object b;

    public ar3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((er3) obj).handleMessage(message);
                return true;
            case 1:
                xd6 xd6Var = (xd6) obj;
                vd6 vd6Var = xd6Var.c;
                vd6Var.getClass();
                Iterator it = xd6Var.d.iterator();
                while (it.hasNext()) {
                    wd6 wd6Var = (wd6) it.next();
                    if (!wd6Var.d && wd6Var.c) {
                        tn4 g = wd6Var.b.g();
                        wd6Var.b = new w41();
                        wd6Var.c = false;
                        vd6Var.f(wd6Var.a, g);
                    }
                    kpb kpbVar = xd6Var.b;
                    kpbVar.getClass();
                    if (kpbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                ya0 ya0Var = (ya0) obj;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return false;
                            }
                            ((lmb) ya0Var.j).a();
                        } else {
                            ((kmb) ya0Var.i).a();
                        }
                    } else {
                        ((jmb) ya0Var.h).a();
                    }
                } else {
                    ((imb) ya0Var.g).a();
                }
                return true;
        }
    }
}
