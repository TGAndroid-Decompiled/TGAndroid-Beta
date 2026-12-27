package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;
public final class u34 extends TimerTask {
    public final byte a;
    public final Object b;

    public u34(Object obj, byte b) {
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
                an.h3(new g24(this, (byte) 6));
                return;
            case 1:
                if (((ys6) obj).R != null) {
                    an.h3(new m46(this, (byte) 19));
                    return;
                }
                return;
            case 2:
                an.h3(new s28(this, (byte) 16));
                return;
            case 3:
                try {
                    Socket socket = ((pm9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                y57 y57Var = (y57) obj;
                ArrayDeque arrayDeque = (ArrayDeque) y57Var.h;
                if (!arrayDeque.isEmpty() && ((BasePendingResult) y57Var.k) == null && y57Var.a != 0) {
                    fr9 fr9Var = (fr9) y57Var.c;
                    int[] e = pg1.e(arrayDeque);
                    fr9Var.getClass();
                    g4h.e("Must be called from the main thread.");
                    if (!fr9Var.w()) {
                        basePendingResult = fr9.t();
                    } else {
                        plf plfVar = new plf(fr9Var, e);
                        fr9.x(plfVar);
                        basePendingResult = plfVar;
                    }
                    y57Var.k = basePendingResult;
                    basePendingResult.i(new ehh(y57Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
