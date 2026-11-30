package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;
public final class hx3 extends TimerTask {
    public final byte a;
    public final Object b;

    public hx3(Object obj, byte b) {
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
                hl.d3(new xw3(this, (byte) 2));
                return;
            case 1:
                if (((ci6) obj).O != null) {
                    hl.d3(new hb6(this, (byte) 8));
                    return;
                }
                return;
            case 2:
                hl.d3(new qg7(this, (byte) 26));
                return;
            case 3:
                try {
                    Socket socket = ((q89) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                iw6 iw6Var = (iw6) obj;
                ArrayDeque arrayDeque = iw6Var.h;
                if (!arrayDeque.isEmpty() && iw6Var.k == null && iw6Var.b != 0) {
                    kd9 kd9Var = iw6Var.c;
                    int[] e = sd1.e(arrayDeque);
                    kd9Var.getClass();
                    r0f.e("Must be called from the main thread.");
                    if (!kd9Var.w()) {
                        basePendingResult = kd9.t();
                    } else {
                        wid widVar = new wid(kd9Var, e);
                        kd9.x(widVar);
                        basePendingResult = widVar;
                    }
                    iw6Var.k = basePendingResult;
                    basePendingResult.i(new qef(iw6Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
