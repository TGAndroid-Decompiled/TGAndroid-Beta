package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
public final class pya implements Runnable {
    public final byte a = 0;
    public final p0b b;
    public final TLRPC.TL_error c;
    public final TwoStepVerificationActivity d;
    public final TLObject e;
    public final boolean f;

    public pya(p0b p0bVar, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, TLRPC.TL_error tL_error) {
        this.b = p0bVar;
        this.e = tLObject;
        this.d = twoStepVerificationActivity;
        this.f = z;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        boolean z = this.f;
        TLObject tLObject = this.e;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        TLRPC.TL_error tL_error = this.c;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TL_account.tmpPassword) {
                    TL_account.tmpPassword tmppassword = (TL_account.tmpPassword) tLObject;
                    xgc.h(p0bVar.a).y = tmppassword;
                    xgc.h(p0bVar.a).u(false);
                    p0bVar.x1(tmppassword.tmp_password, twoStepVerificationActivity, z, null);
                    return;
                }
                p0bVar.K1(tL_error, twoStepVerificationActivity, z);
                return;
            default:
                if (tL_error == null && twoStepVerificationActivity != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    TLRPC.TL_inputCheckPasswordSRP e0 = twoStepVerificationActivity.e0();
                    TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
                    gettmppassword.password = e0;
                    gettmppassword.period = 600;
                    ConnectionsManager.getInstance(p0bVar.a).sendRequest(gettmppassword, new jya(p0bVar, twoStepVerificationActivity, z, (byte) 0));
                    return;
                }
                if (twoStepVerificationActivity != null) {
                    twoStepVerificationActivity.t0();
                }
                if (tL_error != null) {
                    str = tL_error.text;
                } else {
                    str = "NULL_ERROR";
                }
                b41.c0(str);
                return;
        }
    }

    public pya(p0b p0bVar, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, TLObject tLObject, boolean z) {
        this.b = p0bVar;
        this.c = tL_error;
        this.d = twoStepVerificationActivity;
        this.e = tLObject;
        this.f = z;
    }
}
