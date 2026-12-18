package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;
public final class ai8 implements ji8 {
    public final Runnable a;
    public final p b;

    public ai8(p pVar, Runnable runnable) {
        this.b = pVar;
        this.a = runnable;
    }

    @Override
    public final boolean c(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard) {
        String str3;
        p pVar = this.b;
        pVar.C0 = tL_paymentSavedCredentialsCard;
        pVar.A0 = str;
        pVar.Y0 = z;
        pVar.B0 = str2;
        pVar.N0 = tL_inputPaymentCredentialsGooglePay;
        m3c[] m3cVarArr = pVar.c0;
        m3c m3cVar = m3cVarArr[0];
        if (m3cVar != null) {
            m3cVar.setVisibility(0);
            m3c m3cVar2 = m3cVarArr[0];
            String str4 = pVar.B0;
            if (str4 != null && str4.length() > 1) {
                str3 = pVar.B0.substring(0, 1).toUpperCase() + pVar.B0.substring(1);
            } else {
                str3 = pVar.B0;
            }
            m3cVar2.b(2131232287, str3, on6.M0(2131747020, null), true);
            m3c m3cVar3 = m3cVarArr[1];
            if (m3cVar3 != null) {
                m3cVar3.setVisibility(0);
            }
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    @Override
    public final void b() {
    }

    @Override
    public final void a(TL_account.Password password) {
    }

    @Override
    public final void d(TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo) {
    }
}
