package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.p;
public final class ij8 implements rj8 {
    public final Runnable a;
    public final p b;

    public ij8(p pVar, Runnable runnable) {
        this.b = pVar;
        this.a = runnable;
    }

    @Override
    public final boolean d(String str, String str2, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, s6c s6cVar) {
        String str3;
        p pVar = this.b;
        pVar.C0 = s6cVar;
        pVar.A0 = str;
        pVar.Y0 = z;
        pVar.B0 = str2;
        pVar.N0 = tL_inputPaymentCredentialsGooglePay;
        sod[] sodVarArr = pVar.c0;
        sod sodVar = sodVarArr[0];
        if (sodVar != null) {
            sodVar.setVisibility(0);
            sod sodVar2 = sodVarArr[0];
            String str4 = pVar.B0;
            if (str4 != null && str4.length() > 1) {
                str3 = pVar.B0.substring(0, 1).toUpperCase() + pVar.B0.substring(1);
            } else {
                str3 = pVar.B0;
            }
            sodVar2.b(2131232288, str3, qo6.M0(2131746979, null), true);
            sod sodVar3 = sodVarArr[1];
            if (sodVar3 != null) {
                sodVar3.setVisibility(0);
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
    public final void c(jfd jfdVar) {
    }
}
