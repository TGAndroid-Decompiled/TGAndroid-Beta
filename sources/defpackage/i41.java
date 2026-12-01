package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class i41 implements Runnable {
    public final byte a;
    public final j41 b;

    public i41(j41 j41Var, byte b) {
        this.a = b;
        this.b = j41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j41 j41Var = this.b;
        switch (b) {
            case 0:
                j41Var.b();
                return;
            case 1:
                TL_account.disablePeerConnectedBot disablepeerconnectedbot = new TL_account.disablePeerConnectedBot();
                int i = j41Var.a;
                disablepeerconnectedbot.peer = fg7.s1(i).j1(j41Var.s);
                ConnectionsManager.getInstance(i).sendRequest(disablepeerconnectedbot, null);
                SharedPreferences.Editor edit = fg7.s1(i).X3.edit();
                SharedPreferences.Editor remove = edit.remove("dialog_botid" + j41Var.s);
                SharedPreferences.Editor remove2 = remove.remove("dialog_boturl" + j41Var.s);
                remove2.remove("dialog_botflags" + j41Var.s).apply();
                nr7.f(i).k(80, Long.valueOf(j41Var.s));
                k41.a(i).f = false;
                return;
            default:
                y01.u(j41Var.getContext(), j41Var.y);
                return;
        }
    }
}
