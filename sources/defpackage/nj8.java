package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_payments_validateRequestedInfo;
import org.telegram.ui.p;
public final class nj8 implements wj8 {
    public final Runnable a;
    public final p b;

    public nj8(p pVar, Runnable runnable) {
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
        n5c[] n5cVarArr = pVar.c0;
        n5c n5cVar = n5cVarArr[0];
        if (n5cVar != null) {
            n5cVar.setVisibility(0);
            n5c n5cVar2 = n5cVarArr[0];
            String str4 = pVar.B0;
            if (str4 != null && str4.length() > 1) {
                str3 = pVar.B0.substring(0, 1).toUpperCase() + pVar.B0.substring(1);
            } else {
                str3 = pVar.B0;
            }
            n5cVar2.b(2131232288, str3, xo6.M0(2131746976, null), true);
            n5c n5cVar3 = n5cVarArr[1];
            if (n5cVar3 != null) {
                n5cVar3.setVisibility(0);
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
    public final void d(TLMethod_payments_validateRequestedInfo tLMethod_payments_validateRequestedInfo) {
    }
}
