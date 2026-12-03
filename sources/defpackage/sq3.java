package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;
public final class sq3 implements Handler.Callback {
    public final byte a;
    public final Object b;

    public sq3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wq3) obj).handleMessage(message);
                return true;
            case 1:
                dc6 dc6Var = (dc6) obj;
                bc6 bc6Var = dc6Var.c;
                bc6Var.getClass();
                Iterator it = dc6Var.d.iterator();
                while (it.hasNext()) {
                    cc6 cc6Var = (cc6) it.next();
                    if (!cc6Var.d && cc6Var.c) {
                        dn4 f = cc6Var.b.f();
                        cc6Var.b = new m41();
                        cc6Var.c = false;
                        bc6Var.b(cc6Var.a, f);
                    }
                    tmb tmbVar = dc6Var.b;
                    tmbVar.getClass();
                    if (tmbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                oa0 oa0Var = (oa0) obj;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return false;
                            }
                            ((ujb) oa0Var.j).a();
                        } else {
                            ((tjb) oa0Var.i).a();
                        }
                    } else {
                        ((sjb) oa0Var.h).a();
                    }
                } else {
                    ((rjb) oa0Var.g).a();
                }
                return true;
        }
    }
}
