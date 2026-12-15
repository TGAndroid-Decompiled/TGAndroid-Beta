package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
public final class f98 implements Runnable {
    public final byte a;
    public final h98 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public f98(h98 h98Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = h98Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                h98 h98Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                r98 r98Var = h98Var.e;
                if (tLObject instanceof Vector) {
                    r98Var.E = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        r98Var.E.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    h98Var.a();
                    return;
                }
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    dk.u0(r98Var.getParentActivity(), hi6.M0(2131743378, null), true);
                } else {
                    r98Var.Q1(hi6.M0(2131689472, null), tL_error.text);
                }
                r98Var.R1(true, false);
                return;
            case 1:
                h98 h98Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    h98Var2.e.K = password;
                    TwoStepVerificationActivity.g0(password);
                    h98Var2.b();
                    return;
                }
                return;
            default:
                h98 h98Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    h98Var3.e.K = password2;
                    TwoStepVerificationActivity.g0(password2);
                    Utilities.e.b(new fj7(h98Var3, h98Var3.b, h98Var3.d, (byte) 28));
                    return;
                }
                return;
        }
    }

    public f98(h98 h98Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = h98Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
