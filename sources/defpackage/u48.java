package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
public final class u48 implements Runnable {
    public final byte a;
    public final w48 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public u48(w48 w48Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = w48Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                w48 w48Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                h58 h58Var = w48Var.e;
                if (tLObject instanceof Vector) {
                    h58Var.E = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        h58Var.E.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    w48Var.a();
                    return;
                }
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    ij.u0(h58Var.getParentActivity(), ue6.M0(2131743467, null), true);
                } else {
                    h58Var.O1(ue6.M0(2131689472, null), tL_error.text);
                }
                h58Var.P1(true, false);
                return;
            case 1:
                w48 w48Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    w48Var2.e.K = password;
                    TwoStepVerificationActivity.e0(password);
                    w48Var2.b();
                    return;
                }
                return;
            default:
                w48 w48Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    w48Var3.e.K = password2;
                    TwoStepVerificationActivity.e0(password2);
                    Utilities.e.c(new yg7(w48Var3, w48Var3.b, w48Var3.d, (byte) 23));
                    return;
                }
                return;
        }
    }

    public u48(w48 w48Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = w48Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
