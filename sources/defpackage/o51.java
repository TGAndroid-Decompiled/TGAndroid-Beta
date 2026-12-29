package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class o51 implements Runnable {
    public final byte a;
    public final p51 b;

    public o51(p51 p51Var, byte b) {
        this.a = b;
        this.b = p51Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p51 p51Var = this.b;
        switch (b) {
            case 0:
                p51Var.b();
                return;
            case 1:
                ?? tLMethod = new TLMethod();
                int i = p51Var.a;
                tLMethod.peer = mk7.w1(i).n1(p51Var.s);
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, null);
                SharedPreferences.Editor edit = mk7.w1(i).c4.edit();
                SharedPreferences.Editor remove = edit.remove("dialog_botid" + p51Var.s);
                SharedPreferences.Editor remove2 = remove.remove("dialog_boturl" + p51Var.s);
                remove2.remove("dialog_botflags" + p51Var.s).apply();
                ex7.f(i).k(82, Long.valueOf(p51Var.s));
                q51.a(i).f = false;
                return;
            default:
                f21.u(p51Var.getContext(), p51Var.y);
                return;
        }
    }
}
