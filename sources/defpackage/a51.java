package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class a51 implements Runnable {
    public final byte a;
    public final b51 b;

    public a51(b51 b51Var, byte b) {
        this.a = b;
        this.b = b51Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b51 b51Var = this.b;
        switch (b) {
            case 0:
                b51Var.b();
                return;
            case 1:
                TL_account.disablePeerConnectedBot disablepeerconnectedbot = new TL_account.disablePeerConnectedBot();
                int i = b51Var.a;
                disablepeerconnectedbot.peer = qh7.s1(i).j1(b51Var.s);
                ConnectionsManager.getInstance(i).sendRequest(disablepeerconnectedbot, null);
                SharedPreferences.Editor edit = qh7.s1(i).Z3.edit();
                SharedPreferences.Editor remove = edit.remove("dialog_botid" + b51Var.s);
                SharedPreferences.Editor remove2 = remove.remove("dialog_boturl" + b51Var.s);
                remove2.remove("dialog_botflags" + b51Var.s).apply();
                yt7.f(i).k(82, Long.valueOf(b51Var.s));
                c51.a(i).f = false;
                return;
            default:
                q11.u(b51Var.getContext(), b51Var.y);
                return;
        }
    }
}
