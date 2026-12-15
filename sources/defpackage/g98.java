package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
public final class g98 implements Runnable {
    public final byte a;
    public final i98 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public g98(i98 i98Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = i98Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                i98 i98Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                s98 s98Var = i98Var.e;
                if (tLObject instanceof Vector) {
                    s98Var.E = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        s98Var.E.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    i98Var.a();
                    return;
                }
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    dk.u0(s98Var.getParentActivity(), ii6.M0(2131743378, null), true);
                } else {
                    s98Var.Q1(ii6.M0(2131689472, null), tL_error.text);
                }
                s98Var.R1(true, false);
                return;
            case 1:
                i98 i98Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    i98Var2.e.K = password;
                    TwoStepVerificationActivity.g0(password);
                    i98Var2.b();
                    return;
                }
                return;
            default:
                i98 i98Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    i98Var3.e.K = password2;
                    TwoStepVerificationActivity.g0(password2);
                    Utilities.e.b(new gj7(i98Var3, i98Var3.b, i98Var3.d, (byte) 28));
                    return;
                }
                return;
        }
    }

    public g98(i98 i98Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = i98Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
