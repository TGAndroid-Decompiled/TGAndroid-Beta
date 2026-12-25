package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_account_disablePeerConnectedBot;
public final class u61 implements Runnable {
    public final byte a;
    public final v61 b;

    public u61(v61 v61Var, byte b) {
        this.a = b;
        this.b = v61Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v61 v61Var = this.b;
        switch (b) {
            case 0:
                v61Var.b();
                return;
            case 1:
                TLMethod_account_disablePeerConnectedBot tLMethod_account_disablePeerConnectedBot = new TLMethod_account_disablePeerConnectedBot();
                int i = v61Var.a;
                tLMethod_account_disablePeerConnectedBot.peer = cq7.w1(i).n1(v61Var.s);
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_disablePeerConnectedBot, null);
                SharedPreferences.Editor edit = cq7.w1(i).c4.edit();
                SharedPreferences.Editor remove = edit.remove("dialog_botid" + v61Var.s);
                SharedPreferences.Editor remove2 = remove.remove("dialog_boturl" + v61Var.s);
                remove2.remove("dialog_botflags" + v61Var.s).apply();
                v28.f(i).k(82, Long.valueOf(v61Var.s));
                w61.a(i).f = false;
                return;
            default:
                k31.u(v61Var.getContext(), v61Var.y);
                return;
        }
    }
}
