package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class qza implements Runnable {
    public final byte a = 1;
    public final c3b b;
    public final TLObject c;
    public final TwoStepVerificationActivity d;
    public final boolean e;
    public final TLRPC.TL_error f;

    public qza(c3b c3bVar, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, TLRPC.TL_error tL_error) {
        this.b = c3bVar;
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
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                if (tL_error == null && twoStepVerificationActivity != null) {
                    p3d p3dVar = (p3d) tLObject;
                    twoStepVerificationActivity.H = p3dVar;
                    TwoStepVerificationActivity.n0(p3dVar);
                    y2c m0 = twoStepVerificationActivity.m0();
                    ?? tLMethod = new TLMethod();
                    tLMethod.password = m0;
                    tLMethod.period = 600;
                    ConnectionsManager.getInstance(c3bVar.a).sendRequest(tLMethod, new jza(c3bVar, twoStepVerificationActivity, z, (byte) 1));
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
                u41.c0(str);
                return;
            default:
                if (tLObject instanceof p4d) {
                    p4d p4dVar = (p4d) tLObject;
                    b6f.h(c3bVar.a).y = p4dVar;
                    b6f.h(c3bVar.a).u(false);
                    c3bVar.C1(p4dVar.tmp_password, twoStepVerificationActivity, z, null);
                    return;
                }
                c3bVar.P1(tL_error, twoStepVerificationActivity, z);
                return;
        }
    }

    public qza(c3b c3bVar, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, TLObject tLObject, boolean z) {
        this.b = c3bVar;
        this.f = tL_error;
        this.d = twoStepVerificationActivity;
        this.c = tLObject;
        this.e = z;
    }
}
