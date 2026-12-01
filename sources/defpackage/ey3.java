package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;
public final class ey3 extends TimerTask {
    public final byte a;
    public final Object b;

    public ey3(Object obj, byte b) {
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
                gl.d3(new zw3(this, (byte) 5));
                return;
            case 1:
                if (((zi6) obj).O != null) {
                    gl.d3(new f96(this, (byte) 11));
                    return;
                }
                return;
            case 2:
                gl.d3(new ja7(this, (byte) 29));
                return;
            case 3:
                try {
                    Socket socket = ((q99) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                fx6 fx6Var = (fx6) obj;
                ArrayDeque arrayDeque = fx6Var.h;
                if (!arrayDeque.isEmpty() && fx6Var.k == null && fx6Var.b != 0) {
                    le9 le9Var = fx6Var.c;
                    int[] e = ee1.e(arrayDeque);
                    le9Var.getClass();
                    t1f.e("Must be called from the main thread.");
                    if (!le9Var.w()) {
                        basePendingResult = le9.t();
                    } else {
                        wjd wjdVar = new wjd(le9Var, e);
                        le9.x(wjdVar);
                        basePendingResult = wjdVar;
                    }
                    fx6Var.k = basePendingResult;
                    basePendingResult.i(new pff(fx6Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
