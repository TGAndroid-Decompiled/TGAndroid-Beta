package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class u41 implements Runnable {
    public final byte a;
    public final v41 b;

    public u41(v41 v41Var, byte b) {
        this.a = b;
        this.b = v41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v41 v41Var = this.b;
        switch (b) {
            case 0:
                v41Var.b();
                return;
            case 1:
                TL_account.disablePeerConnectedBot disablepeerconnectedbot = new TL_account.disablePeerConnectedBot();
                int i = v41Var.a;
                disablepeerconnectedbot.peer = zg7.s1(i).j1(v41Var.s);
                ConnectionsManager.getInstance(i).sendRequest(disablepeerconnectedbot, null);
                SharedPreferences.Editor edit = zg7.s1(i).X3.edit();
                SharedPreferences.Editor remove = edit.remove("dialog_botid" + v41Var.s);
                SharedPreferences.Editor remove2 = remove.remove("dialog_boturl" + v41Var.s);
                remove2.remove("dialog_botflags" + v41Var.s).apply();
                es7.f(i).k(80, Long.valueOf(v41Var.s));
                w41.a(i).f = false;
                return;
            default:
                k11.u(v41Var.getContext(), v41Var.y);
                return;
        }
    }
}
