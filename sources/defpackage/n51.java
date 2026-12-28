package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class n51 implements Runnable {
    public final byte a;
    public final o51 b;

    public n51(o51 o51Var, byte b) {
        this.a = b;
        this.b = o51Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o51 o51Var = this.b;
        switch (b) {
            case 0:
                o51Var.b();
                return;
            case 1:
                ?? tLMethod = new TLMethod();
                int i = o51Var.a;
                tLMethod.peer = gj7.w1(i).n1(o51Var.s);
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, null);
                SharedPreferences.Editor edit = gj7.w1(i).c4.edit();
                SharedPreferences.Editor remove = edit.remove("dialog_botid" + o51Var.s);
                SharedPreferences.Editor remove2 = remove.remove("dialog_boturl" + o51Var.s);
                remove2.remove("dialog_botflags" + o51Var.s).apply();
                yv7.f(i).k(82, Long.valueOf(o51Var.s));
                p51.a(i).f = false;
                return;
            default:
                e21.u(o51Var.getContext(), o51Var.y);
                return;
        }
    }
}
