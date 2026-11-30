package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
public final class n28 implements Runnable {
    public final byte a;
    public final p28 b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public n28(p28 p28Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = p28Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                p28 p28Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                z28 z28Var = p28Var.e;
                if (tLObject instanceof Vector) {
                    z28Var.E = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        z28Var.E.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    p28Var.a();
                    return;
                }
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    ij.u0(z28Var.getParentActivity(), sc6.M0(2131743467, null), true);
                } else {
                    z28Var.O1(sc6.M0(2131689472, null), tL_error.text);
                }
                z28Var.P1(true, false);
                return;
            case 1:
                p28 p28Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    p28Var2.e.K = password;
                    TwoStepVerificationActivity.d0(password);
                    p28Var2.b();
                    return;
                }
                return;
            default:
                p28 p28Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    p28Var3.e.K = password2;
                    TwoStepVerificationActivity.d0(password2);
                    Utilities.e.c(new oe7(p28Var3, p28Var3.b, p28Var3.d, (byte) 24));
                    return;
                }
                return;
        }
    }

    public n28(p28 p28Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = p28Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
