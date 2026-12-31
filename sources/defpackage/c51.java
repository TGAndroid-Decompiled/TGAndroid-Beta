package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class c51 implements Runnable {
    public final byte a;
    public final d51 b;

    public c51(d51 d51Var, byte b) {
        this.a = b;
        this.b = d51Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d51 d51Var = this.b;
        switch (b) {
            case 0:
                d51Var.b();
                return;
            case 1:
                ?? tLMethod = new TLMethod();
                int i = d51Var.a;
                tLMethod.peer = gg7.w1(i).n1(d51Var.s);
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, null);
                SharedPreferences.Editor edit = gg7.w1(i).c4.edit();
                SharedPreferences.Editor remove = edit.remove("dialog_botid" + d51Var.s);
                SharedPreferences.Editor remove2 = remove.remove("dialog_boturl" + d51Var.s);
                remove2.remove("dialog_botflags" + d51Var.s).apply();
                ws7.f(i).k(82, Long.valueOf(d51Var.s));
                e51.a(i).f = false;
                return;
            default:
                j4h.u(d51Var.getContext(), d51Var.y);
                return;
        }
    }
}
