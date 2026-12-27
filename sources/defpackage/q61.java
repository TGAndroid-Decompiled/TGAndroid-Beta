package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class q61 implements Runnable {
    public final byte a;
    public final r61 b;

    public q61(r61 r61Var, byte b) {
        this.a = b;
        this.b = r61Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r61 r61Var = this.b;
        switch (b) {
            case 0:
                r61Var.b();
                return;
            case 1:
                ?? tLMethod = new TLMethod();
                int i = r61Var.a;
                tLMethod.peer = kq7.w1(i).n1(r61Var.s);
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, null);
                SharedPreferences.Editor edit = kq7.w1(i).c4.edit();
                SharedPreferences.Editor remove = edit.remove("dialog_botid" + r61Var.s);
                SharedPreferences.Editor remove2 = remove.remove("dialog_boturl" + r61Var.s);
                remove2.remove("dialog_botflags" + r61Var.s).apply();
                e38.f(i).k(82, Long.valueOf(r61Var.s));
                s61.a(i).f = false;
                return;
            default:
                g31.u(r61Var.getContext(), r61Var.y);
                return;
        }
    }
}
