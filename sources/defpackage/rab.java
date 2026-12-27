package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
public final class rab implements Runnable {
    public final byte a = 1;
    public final geb b;
    public final TLObject c;
    public final TwoStepVerificationActivity d;
    public final boolean e;
    public final TLRPC.TL_error f;

    public rab(geb gebVar, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, TLRPC.TL_error tL_error) {
        this.b = gebVar;
        this.c = tLObject;
        this.d = twoStepVerificationActivity;
        this.e = z;
        this.f = tL_error;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.f;
        boolean z = this.e;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        TLObject tLObject = this.c;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                if (tL_error == null && twoStepVerificationActivity != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.n0(password);
                    d4c m0 = twoStepVerificationActivity.m0();
                    ?? tLMethod = new TLMethod();
                    tLMethod.password = m0;
                    tLMethod.period = 600;
                    ConnectionsManager.getInstance(gebVar.a).sendRequest(tLMethod, new kab(gebVar, twoStepVerificationActivity, z, (byte) 1));
                    return;
                }
                if (twoStepVerificationActivity != null) {
                    twoStepVerificationActivity.B0();
                }
                if (tL_error != null) {
                    str = tL_error.text;
                } else {
                    str = "NULL_ERROR";
                }
                x51.c0(str);
                return;
            default:
                if (tLObject instanceof whc) {
                    whc whcVar = (whc) tLObject;
                    mfe.h(gebVar.a).y = whcVar;
                    mfe.h(gebVar.a).u(false);
                    gebVar.C1(whcVar.tmp_password, twoStepVerificationActivity, z, null);
                    return;
                }
                gebVar.P1(tL_error, twoStepVerificationActivity, z);
                return;
        }
    }

    public rab(geb gebVar, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, TLObject tLObject, boolean z) {
        this.b = gebVar;
        this.f = tL_error;
        this.d = twoStepVerificationActivity;
        this.c = tLObject;
        this.e = z;
    }
}
