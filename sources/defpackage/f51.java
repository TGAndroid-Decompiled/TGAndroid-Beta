package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class f51 implements Runnable {
    public final byte a;
    public final g51 b;

    public f51(g51 g51Var, byte b) {
        this.a = b;
        this.b = g51Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g51 g51Var = this.b;
        switch (b) {
            case 0:
                g51Var.b();
                return;
            case 1:
                TL_account.disablePeerConnectedBot disablepeerconnectedbot = new TL_account.disablePeerConnectedBot();
                int i = g51Var.a;
                disablepeerconnectedbot.peer = xi7.s1(i).j1(g51Var.s);
                ConnectionsManager.getInstance(i).sendRequest(disablepeerconnectedbot, null);
                SharedPreferences.Editor edit = xi7.s1(i).Z3.edit();
                SharedPreferences.Editor remove = edit.remove("dialog_botid" + g51Var.s);
                SharedPreferences.Editor remove2 = remove.remove("dialog_boturl" + g51Var.s);
                remove2.remove("dialog_botflags" + g51Var.s).apply();
                dv7.f(i).k(82, Long.valueOf(g51Var.s));
                h51.a(i).f = false;
                return;
            default:
                v11.u(g51Var.getContext(), g51Var.y);
                return;
        }
    }
}
