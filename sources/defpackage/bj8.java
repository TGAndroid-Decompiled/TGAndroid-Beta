package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;
public final class bj8 implements rj8 {
    public final p a;

    public bj8(p pVar) {
        this.a = pVar;
    }

    @Override
    public final void c(jfd jfdVar) {
        p pVar = this.a;
        pVar.M0 = jfdVar;
        pVar.P0(jfdVar.info);
    }

    @Override
    public final boolean d(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, s6c s6cVar) {
        return false;
    }

    @Override
    public final void b() {
    }

    @Override
    public final void a(TL_account.Password password) {
    }
}
