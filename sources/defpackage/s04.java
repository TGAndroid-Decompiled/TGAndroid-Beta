package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;
public final class s04 extends TimerTask {
    public final byte a;
    public final Object b;

    public s04(Object obj, byte b) {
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
                nm.h3(new xy3(this, (byte) 8));
                return;
            case 1:
                if (((mn6) obj).R != null) {
                    nm.h3(new yy5(this, (byte) 23));
                    return;
                }
                return;
            case 2:
                nm.h3(new kv7(this, (byte) 20));
                return;
            case 3:
                try {
                    Socket socket = ((gf9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                h07 h07Var = (h07) obj;
                ArrayDeque arrayDeque = (ArrayDeque) h07Var.h;
                if (!arrayDeque.isEmpty() && ((BasePendingResult) h07Var.k) == null && h07Var.a != 0) {
                    sj9 sj9Var = (sj9) h07Var.c;
                    int[] e = hf1.e(arrayDeque);
                    sj9Var.getClass();
                    ryh.e("Must be called from the main thread.");
                    if (!sj9Var.w()) {
                        basePendingResult = sj9.t();
                    } else {
                        rfg rfgVar = new rfg(sj9Var, e);
                        sj9.x(rfgVar);
                        basePendingResult = rfgVar;
                    }
                    h07Var.k = basePendingResult;
                    basePendingResult.i(new fbi(h07Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
