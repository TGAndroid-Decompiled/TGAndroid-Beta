package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;
public final class jj8 implements rj8 {
    public final p a;

    public jj8(p pVar) {
        this.a = pVar;
    }

    @Override
    public final void a(TL_account.Password password) {
        this.a.e0 = password;
    }

    @Override
    public final void b() {
        this.a.j0 = null;
    }

    @Override
    public final boolean d(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, s6c s6cVar) {
        p pVar = this.a;
        rj8 rj8Var = pVar.X;
        if (rj8Var != null) {
            rj8Var.d(str, str2, z, tL_inputPaymentCredentialsGooglePay, s6cVar);
        }
        if (pVar.W0) {
            pVar.removeSelfFromStack();
        }
        if (pVar.X != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(jfd jfdVar) {
    }
}
