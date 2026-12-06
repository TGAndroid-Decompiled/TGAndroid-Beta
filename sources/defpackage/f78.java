package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
public final class f78 implements Runnable {
    public final byte a;
    public final h78 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public f78(h78 h78Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = h78Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                h78 h78Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                r78 r78Var = h78Var.e;
                if (tLObject instanceof Vector) {
                    r78Var.E = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        r78Var.E.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    h78Var.a();
                    return;
                }
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    xj.u0(r78Var.getParentActivity(), fg6.M0(2131743417, null), true);
                } else {
                    r78Var.P1(fg6.M0(2131689472, null), tL_error.text);
                }
                r78Var.Q1(true, false);
                return;
            case 1:
                h78 h78Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    h78Var2.e.K = password;
                    TwoStepVerificationActivity.f0(password);
                    h78Var2.b();
                    return;
                }
                return;
            default:
                h78 h78Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    h78Var3.e.K = password2;
                    TwoStepVerificationActivity.f0(password2);
                    Utilities.e.b(new ci7(h78Var3, h78Var3.b, h78Var3.d, (byte) 25));
                    return;
                }
                return;
        }
    }

    public f78(h78 h78Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = h78Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
