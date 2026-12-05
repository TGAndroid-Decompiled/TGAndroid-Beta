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
                nc6 nc6Var = (nc6) obj;
                lc6 lc6Var = nc6Var.c;
                lc6Var.getClass();
                Iterator it = nc6Var.d.iterator();
                while (it.hasNext()) {
                    mc6 mc6Var = (mc6) it.next();
                    if (!mc6Var.d && mc6Var.c) {
                        nn4 f = mc6Var.b.f();
                        mc6Var.b = new m41();
                        mc6Var.c = false;
                        lc6Var.e(mc6Var.a, f);
                    }
                    gob gobVar = nc6Var.b;
                    gobVar.getClass();
                    if (gobVar.a.hasMessages(1)) {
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
                            ((hlb) oa0Var.j).a();
                        } else {
                            ((glb) oa0Var.i).a();
                        }
                    } else {
                        ((flb) oa0Var.h).a();
                    }
                } else {
                    ((elb) oa0Var.g).a();
                }
                return true;
        }
    }
}
