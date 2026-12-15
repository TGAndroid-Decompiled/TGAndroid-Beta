package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_account;
public final class tua implements Runnable {
    public final byte a;
    public final vua b;

    public tua(vua vuaVar, byte b) {
        this.a = b;
        this.b = vuaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vua vuaVar = this.b;
        switch (b) {
            case 0:
                xua xuaVar = vuaVar.a;
                if (xuaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = vuaVar.a("background");
                    if (!xuaVar.g && xuaVar.e()) {
                        xuaVar.c(a);
                        xuaVar.j();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                vuaVar.b = null;
                vuaVar.c = 0;
                if (vuaVar.d != null) {
                    Utilities.d.a(vuaVar.d);
                    vuaVar.d = null;
                }
                xua xuaVar2 = vuaVar.a;
                xuaVar2.i = null;
                xuaVar2.f = 0;
                xuaVar2.e = 0;
                if (!xuaVar2.g) {
                    xuaVar2.a();
                    return;
                }
                return;
            case 2:
                vuaVar.d = null;
                xua xuaVar3 = vuaVar.a;
                if (xuaVar3.e()) {
                    TL_account.inputSimBindDiagnosticEvent a2 = vuaVar.a("subscription_changed");
                    if (!xuaVar3.g && xuaVar3.e()) {
                        xuaVar3.c(a2);
                        xuaVar3.j();
                        return;
                    }
                    return;
                }
                return;
            default:
                vuaVar.a.i = vuaVar.a("login");
                return;
        }
    }
}
