package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;
public final class qr3 implements Handler.Callback {
    public final byte a;
    public final Object b;

    public qr3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ur3) obj).handleMessage(message);
                return true;
            case 1:
                xe6 xe6Var = (xe6) obj;
                ve6 ve6Var = xe6Var.c;
                ve6Var.getClass();
                Iterator it = xe6Var.d.iterator();
                while (it.hasNext()) {
                    we6 we6Var = (we6) it.next();
                    if (!we6Var.d && we6Var.c) {
                        io4 f = we6Var.b.f();
                        we6Var.b = new w41();
                        we6Var.c = false;
                        ve6Var.e(we6Var.a, f);
                    }
                    erb erbVar = xe6Var.b;
                    erbVar.getClass();
                    if (erbVar.a.hasMessages(1)) {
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
                            ((eob) za0Var.j).a();
                        } else {
                            ((dob) za0Var.i).a();
                        }
                    } else {
                        ((cob) za0Var.h).a();
                    }
                } else {
                    ((bob) za0Var.g).a();
                }
                return true;
        }
    }
}
