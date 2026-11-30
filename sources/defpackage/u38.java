package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
public final class u38 implements Runnable {
    public final byte a;
    public final w38 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public u38(w38 w38Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = w38Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                w38 w38Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                g48 g48Var = w38Var.e;
                if (tLObject instanceof Vector) {
                    g48Var.E = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        g48Var.E.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    w38Var.a();
                    return;
                }
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    jj.u0(g48Var.getParentActivity(), xd6.M0(2131743467, null), true);
                } else {
                    g48Var.O1(xd6.M0(2131689472, null), tL_error.text);
                }
                g48Var.P1(true, false);
                return;
            case 1:
                w38 w38Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    w38Var2.e.K = password;
                    TwoStepVerificationActivity.e0(password);
                    w38Var2.b();
                    return;
                }
                return;
            default:
                w38 w38Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    w38Var3.e.K = password2;
                    TwoStepVerificationActivity.e0(password2);
                    Utilities.e.c(new qf7(w38Var3, w38Var3.b, w38Var3.d, (byte) 24));
                    return;
                }
                return;
        }
    }

    public u38(w38 w38Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = w38Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
