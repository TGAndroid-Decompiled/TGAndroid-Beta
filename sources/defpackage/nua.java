package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_account;
public final class nua implements Runnable {
    public final byte a;
    public final pua b;

    public nua(pua puaVar, byte b) {
        this.a = b;
        this.b = puaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pua puaVar = this.b;
        switch (b) {
            case 0:
                rua ruaVar = puaVar.a;
                if (ruaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = puaVar.a("background");
                    if (!ruaVar.g && ruaVar.e()) {
                        ruaVar.c(a);
                        ruaVar.j();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                puaVar.b = null;
                puaVar.c = 0;
                if (puaVar.d != null) {
                    Utilities.d.a(puaVar.d);
                    puaVar.d = null;
                }
                rua ruaVar2 = puaVar.a;
                ruaVar2.i = null;
                ruaVar2.f = 0;
                ruaVar2.e = 0;
                if (!ruaVar2.g) {
                    ruaVar2.a();
                    return;
                }
                return;
            case 2:
                puaVar.d = null;
                rua ruaVar3 = puaVar.a;
                if (ruaVar3.e()) {
                    TL_account.inputSimBindDiagnosticEvent a2 = puaVar.a("subscription_changed");
                    if (!ruaVar3.g && ruaVar3.e()) {
                        ruaVar3.c(a2);
                        ruaVar3.j();
                        return;
                    }
                    return;
                }
                return;
            default:
                puaVar.a.i = puaVar.a("login");
                return;
        }
    }
}
