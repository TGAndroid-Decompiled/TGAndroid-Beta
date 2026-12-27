package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
public final class fh8 implements Runnable {
    public final byte a;
    public final hh8 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public fh8(hh8 hh8Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = hh8Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                hh8 hh8Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                rh8 rh8Var = hh8Var.e;
                if (tLObject instanceof Vector) {
                    rh8Var.H = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        rh8Var.H.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    hh8Var.a();
                    return;
                }
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    dl.u0(rh8Var.getParentActivity(), qo6.M0(2131743269, null), true);
                } else {
                    rh8Var.X1(qo6.M0(2131689472, null), tL_error.text);
                }
                rh8Var.Y1(true, false);
                return;
            case 1:
                hh8 hh8Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    hh8Var2.e.N = password;
                    TwoStepVerificationActivity.n0(password);
                    hh8Var2.b();
                    return;
                }
                return;
            default:
                hh8 hh8Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    hh8Var3.e.N = password2;
                    TwoStepVerificationActivity.n0(password2);
                    Utilities.e.b(new m98(hh8Var3, hh8Var3.b, hh8Var3.d, (byte) 4));
                    return;
                }
                return;
        }
    }

    public fh8(hh8 hh8Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = hh8Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
