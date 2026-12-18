package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;
public final class r24 extends TimerTask {
    public final byte a;
    public final Object b;

    public r24(Object obj, byte b) {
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
                cm.f3(new b24(this, (byte) 3));
                return;
            case 1:
                if (((ur6) obj).R != null) {
                    cm.f3(new nd6(this, (byte) 13));
                    return;
                }
                return;
            case 2:
                cm.f3(new p88(this, (byte) 10));
                return;
            case 3:
                try {
                    Socket socket = ((bl9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                t47 t47Var = (t47) obj;
                ArrayDeque arrayDeque = (ArrayDeque) t47Var.h;
                if (!arrayDeque.isEmpty() && ((BasePendingResult) t47Var.k) == null && t47Var.a != 0) {
                    tp9 tp9Var = (tp9) t47Var.c;
                    int[] e = vf1.e(arrayDeque);
                    tp9Var.getClass();
                    mif.e("Must be called from the main thread.");
                    if (!tp9Var.w()) {
                        basePendingResult = tp9.t();
                    } else {
                        uzd uzdVar = new uzd(tp9Var, e);
                        tp9.x(uzdVar);
                        basePendingResult = uzdVar;
                    }
                    t47Var.k = basePendingResult;
                    basePendingResult.i(new lvf(t47Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
