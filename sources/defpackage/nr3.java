package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;
public final class nr3 implements Handler.Callback {
    public final byte a;
    public final Object b;

    public nr3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((rr3) obj).handleMessage(message);
                return true;
            case 1:
                se6 se6Var = (se6) obj;
                qe6 qe6Var = se6Var.c;
                qe6Var.getClass();
                Iterator it = se6Var.d.iterator();
                while (it.hasNext()) {
                    re6 re6Var = (re6) it.next();
                    if (!re6Var.d && re6Var.c) {
                        fo4 f = re6Var.b.f();
                        re6Var.b = new w41();
                        re6Var.c = false;
                        qe6Var.e(re6Var.a, f);
                    }
                    rqb rqbVar = se6Var.b;
                    rqbVar.getClass();
                    if (rqbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                za0 za0Var = (za0) obj;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return false;
                            }
                            ((snb) za0Var.j).a();
                        } else {
                            ((rnb) za0Var.i).a();
                        }
                    } else {
                        ((qnb) za0Var.h).a();
                    }
                } else {
                    ((pnb) za0Var.g).a();
                }
                return true;
        }
    }
}
