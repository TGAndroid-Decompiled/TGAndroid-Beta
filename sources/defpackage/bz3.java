package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;
public final class bz3 extends TimerTask {
    public final byte a;
    public final Object b;

    public bz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        BasePendingResult basePendingResult;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pm.h3(new xx3(this, (byte) 5));
                return;
            case 1:
                if (((vj6) obj).R != null) {
                    pm.h3(new zv5(this, (byte) 20));
                    return;
                }
                return;
            case 2:
                try {
                    Socket socket = ((v99) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                kw6 kw6Var = (kw6) obj;
                ArrayDeque arrayDeque = (ArrayDeque) kw6Var.h;
                if (!arrayDeque.isEmpty() && ((BasePendingResult) kw6Var.k) == null && kw6Var.a != 0) {
                    ie9 ie9Var = (ie9) kw6Var.c;
                    int[] e = se1.e(arrayDeque);
                    ie9Var.getClass();
                    z6i.e("Must be called from the main thread.");
                    if (!ie9Var.w()) {
                        basePendingResult = ie9.t();
                    } else {
                        gng gngVar = new gng(ie9Var, e);
                        ie9.x(gngVar);
                        basePendingResult = gngVar;
                    }
                    kw6Var.k = basePendingResult;
                    basePendingResult.i(new sii(kw6Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
