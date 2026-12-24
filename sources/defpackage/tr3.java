package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;
public final class tr3 implements Handler.Callback {
    public final byte a;
    public final Object b;

    public tr3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((xr3) obj).handleMessage(message);
                return true;
            case 1:
                jf6 jf6Var = (jf6) obj;
                hf6 hf6Var = jf6Var.c;
                hf6Var.getClass();
                Iterator it = jf6Var.d.iterator();
                while (it.hasNext()) {
                    if6 if6Var = (if6) it.next();
                    if (!if6Var.d && if6Var.c) {
                        go4 f = if6Var.b.f();
                        if6Var.b = new t41();
                        if6Var.c = false;
                        hf6Var.c(if6Var.a, f);
                    }
                    ktb ktbVar = jf6Var.b;
                    ktbVar.getClass();
                    if (ktbVar.a.hasMessages(1)) {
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
                            ((dqb) za0Var.j).a();
                        } else {
                            ((cqb) za0Var.i).a();
                        }
                    } else {
                        ((bqb) za0Var.h).a();
                    }
                } else {
                    ((aqb) za0Var.g).a();
                }
                return true;
        }
    }
}
