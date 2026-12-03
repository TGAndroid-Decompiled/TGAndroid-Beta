package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
public final class o58 implements Runnable {
    public final byte a;
    public final q58 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public o58(q58 q58Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = q58Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                q58 q58Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                b68 b68Var = q58Var.e;
                if (tLObject instanceof Vector) {
                    b68Var.E = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        b68Var.E.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    q58Var.a();
                    return;
                }
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    rj.u0(b68Var.getParentActivity(), qf6.M0(2131743458, null), true);
                } else {
                    b68Var.P1(qf6.M0(2131689472, null), tL_error.text);
                }
                b68Var.Q1(true, false);
                return;
            case 1:
                q58 q58Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    q58Var2.e.K = password;
                    TwoStepVerificationActivity.f0(password);
                    q58Var2.b();
                    return;
                }
                return;
            default:
                q58 q58Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    q58Var3.e.K = password2;
                    TwoStepVerificationActivity.f0(password2);
                    Utilities.e.b(new vh7(q58Var3, q58Var3.b, q58Var3.d, (byte) 24));
                    return;
                }
                return;
        }
    }

    public o58(q58 q58Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = q58Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
