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
                bc6 bc6Var = (bc6) obj;
                zb6 zb6Var = bc6Var.c;
                zb6Var.getClass();
                Iterator it = bc6Var.d.iterator();
                while (it.hasNext()) {
                    ac6 ac6Var = (ac6) it.next();
                    if (!ac6Var.d && ac6Var.c) {
                        cn4 f = ac6Var.b.f();
                        ac6Var.b = new l41();
                        ac6Var.c = false;
                        zb6Var.b(ac6Var.a, f);
                    }
                    smb smbVar = bc6Var.b;
                    smbVar.getClass();
                    if (smbVar.a.hasMessages(1)) {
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
                            ((tjb) na0Var.j).a();
                        } else {
                            ((sjb) na0Var.i).a();
                        }
                    } else {
                        ((rjb) na0Var.h).a();
                    }
                } else {
                    ((qjb) na0Var.g).a();
                }
                return true;
        }
    }
}
