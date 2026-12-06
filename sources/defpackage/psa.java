package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_account;
public final class psa implements Runnable {
    public final byte a;
    public final rsa b;

    public psa(rsa rsaVar, byte b) {
        this.a = b;
        this.b = rsaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rsa rsaVar = this.b;
        switch (b) {
            case 0:
                tsa tsaVar = rsaVar.a;
                if (tsaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = rsaVar.a("background");
                    if (!tsaVar.g && tsaVar.e()) {
                        tsaVar.c(a);
                        tsaVar.j();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                rsaVar.b = null;
                rsaVar.c = 0;
                if (rsaVar.d != null) {
                    Utilities.d.a(rsaVar.d);
                    rsaVar.d = null;
                }
                tsa tsaVar2 = rsaVar.a;
                tsaVar2.i = null;
                tsaVar2.f = 0;
                tsaVar2.e = 0;
                if (!tsaVar2.g) {
                    tsaVar2.a();
                    return;
                }
                return;
            case 2:
                rsaVar.d = null;
                tsa tsaVar3 = rsaVar.a;
                if (tsaVar3.e()) {
                    TL_account.inputSimBindDiagnosticEvent a2 = rsaVar.a("subscription_changed");
                    if (!tsaVar3.g && tsaVar3.e()) {
                        tsaVar3.c(a2);
                        tsaVar3.j();
                        return;
                    }
                    return;
                }
                return;
            default:
                rsaVar.a.i = rsaVar.a("login");
                return;
        }
    }
}
