package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_account;
public final class csa implements Runnable {
    public final byte a;
    public final esa b;

    public csa(esa esaVar, byte b) {
        this.a = b;
        this.b = esaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        esa esaVar = this.b;
        switch (b) {
            case 0:
                gsa gsaVar = esaVar.a;
                if (gsaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = esaVar.a("background");
                    if (!gsaVar.g && gsaVar.e()) {
                        gsaVar.c(a);
                        gsaVar.j();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                esaVar.b = null;
                esaVar.c = 0;
                if (esaVar.d != null) {
                    Utilities.d.a(esaVar.d);
                    esaVar.d = null;
                }
                gsa gsaVar2 = esaVar.a;
                gsaVar2.i = null;
                gsaVar2.f = 0;
                gsaVar2.e = 0;
                if (!gsaVar2.g) {
                    gsaVar2.a();
                    return;
                }
                return;
            case 2:
                esaVar.d = null;
                gsa gsaVar3 = esaVar.a;
                if (gsaVar3.e()) {
                    TL_account.inputSimBindDiagnosticEvent a2 = esaVar.a("subscription_changed");
                    if (!gsaVar3.g && gsaVar3.e()) {
                        gsaVar3.c(a2);
                        gsaVar3.j();
                        return;
                    }
                    return;
                }
                return;
            default:
                esaVar.a.i = esaVar.a("login");
                return;
        }
    }
}
