package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;
public final class iz3 extends TimerTask {
    public final byte a;
    public final Object b;

    public iz3(Object obj, byte b) {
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
                bm.f3(new ux3(this, (byte) 6));
                return;
            case 1:
                if (((pl6) obj).O != null) {
                    bm.f3(new l66(this, (byte) 15));
                    return;
                }
                return;
            case 2:
                bm.f3(new o28(this, (byte) 8));
                return;
            case 3:
                try {
                    Socket socket = ((hd9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                uz6 uz6Var = (uz6) obj;
                ArrayDeque arrayDeque = uz6Var.h;
                if (!arrayDeque.isEmpty() && uz6Var.k == null && uz6Var.b != 0) {
                    yh9 yh9Var = uz6Var.c;
                    int[] e = bf1.e(arrayDeque);
                    yh9Var.getClass();
                    o5f.e("Must be called from the main thread.");
                    if (!yh9Var.w()) {
                        basePendingResult = yh9.t();
                    } else {
                        nnd nndVar = new nnd(yh9Var, e);
                        yh9.x(nndVar);
                        basePendingResult = nndVar;
                    }
                    uz6Var.k = basePendingResult;
                    basePendingResult.i(new gjf(uz6Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
