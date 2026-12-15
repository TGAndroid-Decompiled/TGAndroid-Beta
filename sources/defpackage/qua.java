package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_account;
public final class qua implements Runnable {
    public final byte a;
    public final sua b;

    public qua(sua suaVar, byte b) {
        this.a = b;
        this.b = suaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sua suaVar = this.b;
        switch (b) {
            case 0:
                uua uuaVar = suaVar.a;
                if (uuaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = suaVar.a("background");
                    if (!uuaVar.g && uuaVar.e()) {
                        uuaVar.c(a);
                        uuaVar.j();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                suaVar.b = null;
                suaVar.c = 0;
                if (suaVar.d != null) {
                    Utilities.d.a(suaVar.d);
                    suaVar.d = null;
                }
                uua uuaVar2 = suaVar.a;
                uuaVar2.i = null;
                uuaVar2.f = 0;
                uuaVar2.e = 0;
                if (!uuaVar2.g) {
                    uuaVar2.a();
                    return;
                }
                return;
            case 2:
                suaVar.d = null;
                uua uuaVar3 = suaVar.a;
                if (uuaVar3.e()) {
                    TL_account.inputSimBindDiagnosticEvent a2 = suaVar.a("subscription_changed");
                    if (!uuaVar3.g && uuaVar3.e()) {
                        uuaVar3.c(a2);
                        uuaVar3.j();
                        return;
                    }
                    return;
                }
                return;
            default:
                suaVar.a.i = suaVar.a("login");
                return;
        }
    }
}
