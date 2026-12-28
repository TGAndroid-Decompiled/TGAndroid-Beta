package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
public final class va8 implements Runnable {
    public final byte a;
    public final m b;
    public final TLRPC.TL_error c;
    public final TLObject d;

    public va8(m mVar, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = mVar;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        m mVar = this.b;
        switch (b) {
            case 0:
                mVar.i0 = false;
                if (tL_error == null) {
                    p3d p3dVar = (p3d) tLObject;
                    mVar.e0 = p3dVar;
                    if (!TwoStepVerificationActivity.j0(p3dVar, false)) {
                        qk.u0(mVar.getParentActivity(), ki6.M0(2131743269, null), true);
                        return;
                    }
                    yed yedVar = mVar.G0;
                    if (yedVar != null && mVar.e0.has_password) {
                        yedVar.password_missing = false;
                        yedVar.can_save_credentials = true;
                        mVar.Y0();
                    }
                    TwoStepVerificationActivity.n0(mVar.e0);
                    m mVar2 = mVar.j0;
                    if (mVar2 != null) {
                        mVar2.Q0(mVar.e0);
                    }
                    if (!mVar.e0.has_password && mVar.h0 == null) {
                        qa8 qa8Var = new qa8(mVar, (byte) 1);
                        mVar.h0 = qa8Var;
                        nm.i3(qa8Var, 5000L);
                        return;
                    }
                    return;
                }
                return;
            default:
                mVar.E0(tLObject, tL_error);
                return;
        }
    }
}
