package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
public final class n58 implements Runnable {
    public final byte a;
    public final p58 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public n58(p58 p58Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = p58Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                p58 p58Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                a68 a68Var = p58Var.e;
                if (tLObject instanceof Vector) {
                    a68Var.E = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        a68Var.E.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    p58Var.a();
                    return;
                }
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    qj.u0(a68Var.getParentActivity(), of6.M0(2131743461, null), true);
                } else {
                    a68Var.P1(of6.M0(2131689472, null), tL_error.text);
                }
                a68Var.Q1(true, false);
                return;
            case 1:
                p58 p58Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    p58Var2.e.K = password;
                    TwoStepVerificationActivity.f0(password);
                    p58Var2.b();
                    return;
                }
                return;
            default:
                p58 p58Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    p58Var3.e.K = password2;
                    TwoStepVerificationActivity.f0(password2);
                    Utilities.e.c(new th7(p58Var3, p58Var3.b, p58Var3.d, (byte) 24));
                    return;
                }
                return;
        }
    }

    public n58(p58 p58Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = p58Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
