package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class k1b implements Runnable {
    public final byte a = 1;
    public final v4b b;
    public final TLObject c;
    public final TwoStepVerificationActivity d;
    public final boolean e;
    public final TLRPC.TL_error f;

    public k1b(v4b v4bVar, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, TLRPC.TL_error tL_error) {
        this.b = v4bVar;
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
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                if (tL_error == null && twoStepVerificationActivity != null) {
                    j6d j6dVar = (j6d) tLObject;
                    twoStepVerificationActivity.H = j6dVar;
                    TwoStepVerificationActivity.n0(j6dVar);
                    p5c m0 = twoStepVerificationActivity.m0();
                    ?? tLMethod = new TLMethod();
                    tLMethod.password = m0;
                    tLMethod.period = 600;
                    ConnectionsManager.getInstance(v4bVar.a).sendRequest(tLMethod, new d1b(v4bVar, twoStepVerificationActivity, z, (byte) 1));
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
                v41.c0(str);
                return;
            default:
                if (tLObject instanceof j7d) {
                    j7d j7dVar = (j7d) tLObject;
                    t9f.h(v4bVar.a).y = j7dVar;
                    t9f.h(v4bVar.a).u(false);
                    v4bVar.C1(j7dVar.tmp_password, twoStepVerificationActivity, z, null);
                    return;
                }
                v4bVar.P1(tL_error, twoStepVerificationActivity, z);
                return;
        }
    }

    public k1b(v4b v4bVar, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, TLObject tLObject, boolean z) {
        this.b = v4bVar;
        this.f = tL_error;
        this.d = twoStepVerificationActivity;
        this.c = tLObject;
        this.e = z;
    }
}
