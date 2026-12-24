package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_payments_validateRequestedInfo;
import org.telegram.ui.p;
public final class fj8 implements wj8 {
    public final p a;

    public fj8(p pVar) {
        this.a = pVar;
    }

    @Override
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        return false;
    }

    @Override
    public final void d(TLMethod_payments_validateRequestedInfo tLMethod_payments_validateRequestedInfo) {
        p pVar = this.a;
        pVar.M0 = tLMethod_payments_validateRequestedInfo;
        pVar.P0(tLMethod_payments_validateRequestedInfo.info);
    }

    @Override
    public final void b() {
    }

    @Override
    public final void a(TL_account.Password password) {
    }
}
