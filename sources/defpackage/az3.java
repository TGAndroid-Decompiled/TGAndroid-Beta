package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;
public final class az3 extends TimerTask {
    public final byte a;
    public final Object b;

    public az3(Object obj, byte b) {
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
                pl.e3(new zx3(this, (byte) 4));
                return;
            case 1:
                if (((fk6) obj).O != null) {
                    pl.e3(new ka6(this, (byte) 11));
                    return;
                }
                return;
            case 2:
                pl.e3(new s58(this, (byte) 3));
                return;
            case 3:
                try {
                    Socket socket = ((tb9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                ky6 ky6Var = (ky6) obj;
                ArrayDeque arrayDeque = ky6Var.h;
                if (!arrayDeque.isEmpty() && ky6Var.k == null && ky6Var.b != 0) {
                    kg9 kg9Var = ky6Var.c;
                    int[] e = re1.e(arrayDeque);
                    kg9Var.getClass();
                    n4f.e("Must be called from the main thread.");
                    if (!kg9Var.w()) {
                        basePendingResult = kg9.t();
                    } else {
                        pmd pmdVar = new pmd(kg9Var, e);
                        kg9.x(pmdVar);
                        basePendingResult = pmdVar;
                    }
                    ky6Var.k = basePendingResult;
                    basePendingResult.i(new hif(ky6Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
