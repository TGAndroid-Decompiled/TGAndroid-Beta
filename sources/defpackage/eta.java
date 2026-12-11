package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_account;
public final class eta implements Runnable {
    public final byte a;
    public final hta b;

    public eta(hta htaVar, byte b) {
        this.a = b;
        this.b = htaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hta htaVar = this.b;
        switch (b) {
            case 0:
                jta jtaVar = htaVar.a;
                if (jtaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = htaVar.a("background");
                    if (!jtaVar.g && jtaVar.e()) {
                        jtaVar.c(a);
                        jtaVar.j();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                htaVar.b = null;
                htaVar.c = 0;
                if (htaVar.d != null) {
                    Utilities.d.a(htaVar.d);
                    htaVar.d = null;
                }
                jta jtaVar2 = htaVar.a;
                jtaVar2.i = null;
                jtaVar2.f = 0;
                jtaVar2.e = 0;
                if (!jtaVar2.g) {
                    jtaVar2.a();
                    return;
                }
                return;
            case 2:
                htaVar.d = null;
                jta jtaVar3 = htaVar.a;
                if (jtaVar3.e()) {
                    TL_account.inputSimBindDiagnosticEvent a2 = htaVar.a("subscription_changed");
                    if (!jtaVar3.g && jtaVar3.e()) {
                        jtaVar3.c(a2);
                        jtaVar3.j();
                        return;
                    }
                    return;
                }
                return;
            default:
                htaVar.a.i = htaVar.a("login");
                return;
        }
    }
}
