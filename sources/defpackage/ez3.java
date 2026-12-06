package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;
public final class ez3 extends TimerTask {
    public final byte a;
    public final Object b;

    public ez3(Object obj, byte b) {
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
                ul.e3(new dy3(this, (byte) 4));
                return;
            case 1:
                if (((kk6) obj).O != null) {
                    ul.e3(new pa6(this, (byte) 11));
                    return;
                }
                return;
            case 2:
                ul.e3(new k58(this, (byte) 4));
                return;
            case 3:
                try {
                    Socket socket = ((cc9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                py6 py6Var = (py6) obj;
                ArrayDeque arrayDeque = py6Var.h;
                if (!arrayDeque.isEmpty() && py6Var.k == null && py6Var.b != 0) {
                    vg9 vg9Var = py6Var.c;
                    int[] e = we1.e(arrayDeque);
                    vg9Var.getClass();
                    r4f.e("Must be called from the main thread.");
                    if (!vg9Var.w()) {
                        basePendingResult = vg9.t();
                    } else {
                        umd umdVar = new umd(vg9Var, e);
                        vg9.x(umdVar);
                        basePendingResult = umdVar;
                    }
                    py6Var.k = basePendingResult;
                    basePendingResult.i(new nif(py6Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
