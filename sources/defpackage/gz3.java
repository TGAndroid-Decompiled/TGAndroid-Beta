package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;
public final class gz3 extends TimerTask {
    public final byte a;
    public final Object b;

    public gz3(Object obj, byte b) {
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
                am.f3(new fy3(this, (byte) 4));
                return;
            case 1:
                if (((ol6) obj).O != null) {
                    am.f3(new s76(this, (byte) 13));
                    return;
                }
                return;
            case 2:
                am.f3(new w48(this, (byte) 6));
                return;
            case 3:
                try {
                    Socket socket = ((yc9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                iz6 iz6Var = (iz6) obj;
                ArrayDeque arrayDeque = iz6Var.h;
                if (!arrayDeque.isEmpty() && iz6Var.k == null && iz6Var.b != 0) {
                    ph9 ph9Var = iz6Var.c;
                    int[] e = af1.e(arrayDeque);
                    ph9Var.getClass();
                    f5f.e("Must be called from the main thread.");
                    if (!ph9Var.w()) {
                        basePendingResult = ph9.t();
                    } else {
                        gnd gndVar = new gnd(ph9Var, e);
                        ph9.x(gndVar);
                        basePendingResult = gndVar;
                    }
                    iz6Var.k = basePendingResult;
                    basePendingResult.i(new yif(iz6Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
