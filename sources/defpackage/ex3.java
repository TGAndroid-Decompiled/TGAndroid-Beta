package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;
public final class ex3 extends TimerTask {
    public final byte a;
    public final Object b;

    public ex3(Object obj, byte b) {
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
                gl.d3(new uw3(this, (byte) 2));
                return;
            case 1:
                if (((xg6) obj).O != null) {
                    gl.d3(new gb6(this, (byte) 6));
                    return;
                }
                return;
            case 2:
                gl.d3(new vi7(this, (byte) 25));
                return;
            case 3:
                try {
                    Socket socket = ((k79) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                fv6 fv6Var = (fv6) obj;
                ArrayDeque arrayDeque = fv6Var.h;
                if (!arrayDeque.isEmpty() && fv6Var.k == null && fv6Var.b != 0) {
                    dc9 dc9Var = fv6Var.c;
                    int[] e = sd1.e(arrayDeque);
                    dc9Var.getClass();
                    vye.e("Must be called from the main thread.");
                    if (!dc9Var.w()) {
                        basePendingResult = dc9.t();
                    } else {
                        ehd ehdVar = new ehd(dc9Var, e);
                        dc9.x(ehdVar);
                        basePendingResult = ehdVar;
                    }
                    fv6Var.k = basePendingResult;
                    basePendingResult.i(new ycf(fv6Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
