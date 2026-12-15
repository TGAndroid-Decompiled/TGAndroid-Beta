package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;
public final class pr3 implements Handler.Callback {
    public final byte a;
    public final Object b;

    public pr3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((tr3) obj).handleMessage(message);
                return true;
            case 1:
                ue6 ue6Var = (ue6) obj;
                se6 se6Var = ue6Var.c;
                se6Var.getClass();
                Iterator it = ue6Var.d.iterator();
                while (it.hasNext()) {
                    te6 te6Var = (te6) it.next();
                    if (!te6Var.d && te6Var.c) {
                        ho4 f = te6Var.b.f();
                        te6Var.b = new w41();
                        te6Var.c = false;
                        se6Var.e(te6Var.a, f);
                    }
                    yqb yqbVar = ue6Var.b;
                    yqbVar.getClass();
                    if (yqbVar.a.hasMessages(1)) {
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
                            ((znb) za0Var.j).a();
                        } else {
                            ((ynb) za0Var.i).a();
                        }
                    } else {
                        ((xnb) za0Var.h).a();
                    }
                } else {
                    ((wnb) za0Var.g).a();
                }
                return true;
        }
    }
}
