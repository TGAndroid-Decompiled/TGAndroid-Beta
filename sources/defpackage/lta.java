package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_account;
public final class lta implements Runnable {
    public final byte a;
    public final ota b;

    public lta(ota otaVar, byte b) {
        this.a = b;
        this.b = otaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ota otaVar = this.b;
        switch (b) {
            case 0:
                qta qtaVar = otaVar.a;
                if (qtaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = otaVar.a("background");
                    if (!qtaVar.g && qtaVar.e()) {
                        qtaVar.c(a);
                        qtaVar.j();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                otaVar.b = null;
                otaVar.c = 0;
                if (otaVar.d != null) {
                    Utilities.d.a(otaVar.d);
                    otaVar.d = null;
                }
                qta qtaVar2 = otaVar.a;
                qtaVar2.i = null;
                qtaVar2.f = 0;
                qtaVar2.e = 0;
                if (!qtaVar2.g) {
                    qtaVar2.a();
                    return;
                }
                return;
            case 2:
                otaVar.d = null;
                qta qtaVar3 = otaVar.a;
                if (qtaVar3.e()) {
                    TL_account.inputSimBindDiagnosticEvent a2 = otaVar.a("subscription_changed");
                    if (!qtaVar3.g && qtaVar3.e()) {
                        qtaVar3.c(a2);
                        qtaVar3.j();
                        return;
                    }
                    return;
                }
                return;
            default:
                otaVar.a.i = otaVar.a("login");
                return;
        }
    }
}
