package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_account;
public final class o2b implements Runnable {
    public final byte a;
    public final q2b b;

    public o2b(q2b q2bVar, byte b) {
        this.a = b;
        this.b = q2bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q2b q2bVar = this.b;
        switch (b) {
            case 0:
                s2b s2bVar = q2bVar.a;
                if (s2bVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = q2bVar.a("background");
                    if (!s2bVar.g && s2bVar.e()) {
                        s2bVar.c(a);
                        s2bVar.j();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                q2bVar.b = null;
                q2bVar.c = 0;
                if (q2bVar.d != null) {
                    Utilities.d.a(q2bVar.d);
                    q2bVar.d = null;
                }
                s2b s2bVar2 = q2bVar.a;
                s2bVar2.i = null;
                s2bVar2.f = 0;
                s2bVar2.e = 0;
                if (!s2bVar2.g) {
                    s2bVar2.a();
                    return;
                }
                return;
            case 2:
                q2bVar.d = null;
                s2b s2bVar3 = q2bVar.a;
                if (s2bVar3.e()) {
                    TL_account.inputSimBindDiagnosticEvent a2 = q2bVar.a("subscription_changed");
                    if (!s2bVar3.g && s2bVar3.e()) {
                        s2bVar3.c(a2);
                        s2bVar3.j();
                        return;
                    }
                    return;
                }
                return;
            default:
                q2bVar.a.i = q2bVar.a("login");
                return;
        }
    }
}
