package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class q35 implements d8f {
    public final byte a;
    public final z35 b;

    public q35(z35 z35Var, byte b) {
        this.a = b;
        this.b = z35Var;
    }

    @Override
    public final void a(Object obj) {
        gqb gqbVar;
        byte b = this.a;
        z35 z35Var = this.b;
        switch (b) {
            case 0:
                gqb gqbVar2 = (gqb) obj;
                ?? tLMethod = new TLMethod();
                tLMethod.birthday = gqbVar2;
                rzc c2 = gj7.w1(z35Var.a).c2(b6f.h(z35Var.a).e());
                if (c2 != null) {
                    gqbVar = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = gqbVar2;
                } else {
                    gqbVar = null;
                }
                ConnectionsManager.getInstance(z35Var.a).sendRequest(tLMethod, new dp0(z35Var, c2, gqbVar, (byte) 27), 1024);
                gj7.w1(z35Var.a).n2();
                gj7.w1(z35Var.a).C4(0L, "BIRTHDAY_SETUP");
                yv7.f(z35Var.a).k(110, new Object[0]);
                z35Var.h2.O(true);
                return;
            case 1:
                ArrayList arrayList = z35Var.g2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                return;
            default:
                ((Boolean) obj).getClass();
                z35Var.dismiss();
                return;
        }
    }
}
