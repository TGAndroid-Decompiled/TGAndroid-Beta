package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_bots_setCustomVerification;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class pw0 implements we {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public pw0(long j, kyc kycVar, int i, long j2, m98 m98Var) {
        this.b = j;
        this.e = kycVar;
        this.c = i;
        this.d = j2;
        this.f = m98Var;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                mw0 mw0Var = (mw0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    TLMethod_bots_setCustomVerification tLMethod_bots_setCustomVerification = new TLMethod_bots_setCustomVerification();
                    tLMethod_bots_setCustomVerification.enabled = false;
                    int i2 = this.c;
                    tLMethod_bots_setCustomVerification.bot = pq7.v1(i2).r1(this.b);
                    tLMethod_bots_setCustomVerification.peer = pq7.v1(i2).m1(this.d);
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_bots_setCustomVerification, new ln(zArr, mw0Var, (byte) 7));
                    return;
                }
                return;
            default:
                final kyc kycVar = (kyc) obj2;
                final m98 m98Var = (m98) obj;
                final e T = LaunchActivity.T();
                if (T != null) {
                    final TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    final long j = this.b;
                    final int i3 = this.c;
                    final long j2 = this.d;
                    jsc jscVar = new jsc() {
                        @Override
                        public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
                            kyc kycVar2 = kycVar;
                            int i4 = i3;
                            long j3 = j2;
                            e eVar = e.this;
                            m10 m10Var = new m10(kycVar2, i4, j3, eVar, m98Var, (byte) 4);
                            int currentAccount = eVar.getCurrentAccount();
                            boolean[] zArr2 = ud5.a;
                            if (zArr2[currentAccount]) {
                                return;
                            }
                            zArr2[currentAccount] = true;
                            ud5.b(eVar, j, tL_inputCheckPasswordSRP, twoStepVerificationActivity, null, m10Var);
                        }
                    };
                    twoStepVerificationActivity.c0 = (byte) 1;
                    twoStepVerificationActivity.e0 = jscVar;
                    twoStepVerificationActivity.F0(new ld5(T, twoStepVerificationActivity, (byte) 1));
                    return;
                }
                return;
        }
    }

    public pw0(boolean[] zArr, int i, long j, long j2, mw0 mw0Var) {
        this.e = zArr;
        this.c = i;
        this.b = j;
        this.d = j2;
        this.f = mw0Var;
    }
}
