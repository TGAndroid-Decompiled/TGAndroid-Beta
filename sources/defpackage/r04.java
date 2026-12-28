package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;
public final class r04 extends TimerTask {
    public final byte a;
    public final Object b;

    public r04(Object obj, byte b) {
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
                nm.h3(new wy3(this, (byte) 8));
                return;
            case 1:
                if (((qm6) obj).R != null) {
                    nm.h3(new xy5(this, (byte) 21));
                    return;
                }
                return;
            case 2:
                nm.h3(new su7(this, (byte) 18));
                return;
            case 3:
                try {
                    Socket socket = ((od9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                az6 az6Var = (az6) obj;
                ArrayDeque arrayDeque = (ArrayDeque) az6Var.h;
                if (!arrayDeque.isEmpty() && ((BasePendingResult) az6Var.k) == null && az6Var.a != 0) {
                    ai9 ai9Var = (ai9) az6Var.c;
                    int[] e = gf1.e(arrayDeque);
                    ai9Var.getClass();
                    dvh.e("Must be called from the main thread.");
                    if (!ai9Var.w()) {
                        basePendingResult = ai9.t();
                    } else {
                        xbg xbgVar = new xbg(ai9Var, e);
                        ai9.x(xbgVar);
                        basePendingResult = xbgVar;
                    }
                    az6Var.k = basePendingResult;
                    basePendingResult.i(new m7i(az6Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
