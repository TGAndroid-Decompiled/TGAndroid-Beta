package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;
public final class by3 extends TimerTask {
    public final byte a;
    public final Object b;

    public by3(Object obj, byte b) {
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
                hm.c3(new zw3(this, (byte) 4));
                return;
            case 1:
                if (((th6) obj).O != null) {
                    hm.c3(new z76(this, (byte) 11));
                    return;
                }
                return;
            case 2:
                hm.c3(new c97(this, (byte) 27));
                return;
            case 3:
                try {
                    Socket socket = ((r79) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                zv6 zv6Var = (zv6) obj;
                ArrayDeque arrayDeque = zv6Var.h;
                if (!arrayDeque.isEmpty() && zv6Var.k == null && zv6Var.b != 0) {
                    nc9 nc9Var = zv6Var.c;
                    int[] e = re1.e(arrayDeque);
                    nc9Var.getClass();
                    hze.e("Must be called from the main thread.");
                    if (!nc9Var.w()) {
                        basePendingResult = nc9.t();
                    } else {
                        qhd qhdVar = new qhd(nc9Var, e);
                        nc9.x(qhdVar);
                        basePendingResult = qhdVar;
                    }
                    zv6Var.k = basePendingResult;
                    basePendingResult.i(new kdf(zv6Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
