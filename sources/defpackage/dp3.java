package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;
public final class dp3 implements Handler.Callback {
    public final byte a;
    public final Object b;

    public dp3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((hp3) obj).handleMessage(message);
                return true;
            case 1:
                ka6 ka6Var = (ka6) obj;
                ia6 ia6Var = ka6Var.c;
                ia6Var.getClass();
                Iterator it = ka6Var.d.iterator();
                while (it.hasNext()) {
                    ja6 ja6Var = (ja6) it.next();
                    if (!ja6Var.d && ja6Var.c) {
                        ml4 g = ja6Var.b.g();
                        ja6Var.b = new o31();
                        ja6Var.c = false;
                        ia6Var.a(ja6Var.a, g);
                    }
                    ukb ukbVar = ka6Var.b;
                    ukbVar.getClass();
                    if (ukbVar.a.hasMessages(1)) {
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
                            ((vhb) q90Var.j).a();
                        } else {
                            ((uhb) q90Var.i).a();
                        }
                    } else {
                        ((thb) q90Var.h).a();
                    }
                } else {
                    ((shb) q90Var.g).a();
                }
                return true;
        }
    }
}
