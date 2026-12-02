package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;
public final class rq3 implements Handler.Callback {
    public final byte a;
    public final Object b;

    public rq3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vq3) obj).handleMessage(message);
                return true;
            case 1:
                cc6 cc6Var = (cc6) obj;
                ac6 ac6Var = cc6Var.c;
                ac6Var.getClass();
                Iterator it = cc6Var.d.iterator();
                while (it.hasNext()) {
                    bc6 bc6Var = (bc6) it.next();
                    if (!bc6Var.d && bc6Var.c) {
                        dn4 f = bc6Var.b.f();
                        bc6Var.b = new l41();
                        bc6Var.c = false;
                        ac6Var.b(bc6Var.a, f);
                    }
                    tmb tmbVar = cc6Var.b;
                    tmbVar.getClass();
                    if (tmbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                na0 na0Var = (na0) obj;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return false;
                            }
                            ((ujb) na0Var.j).a();
                        } else {
                            ((tjb) na0Var.i).a();
                        }
                    } else {
                        ((sjb) na0Var.h).a();
                    }
                } else {
                    ((rjb) na0Var.g).a();
                }
                return true;
        }
    }
}
