package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_bots_setCustomVerification;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ow0 implements we {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public ow0(long j, cxc cxcVar, int i, long j2, p88 p88Var) {
        this.b = j;
        this.e = cxcVar;
        this.c = i;
        this.d = j2;
        this.f = p88Var;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                lw0 lw0Var = (lw0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    TLMethod_bots_setCustomVerification tLMethod_bots_setCustomVerification = new TLMethod_bots_setCustomVerification();
                    tLMethod_bots_setCustomVerification.enabled = false;
                    int i2 = this.c;
                    tLMethod_bots_setCustomVerification.bot = cq7.w1(i2).s1(this.b);
                    tLMethod_bots_setCustomVerification.peer = cq7.w1(i2).n1(this.d);
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_bots_setCustomVerification, new ln(zArr, lw0Var, (byte) 7));
                    return;
                }
                return;
            default:
                final cxc cxcVar = (cxc) obj2;
                final p88 p88Var = (p88) obj;
                final e T = LaunchActivity.T();
                if (T != null) {
                    final TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    final long j = this.b;
                    final int i3 = this.c;
                    final long j2 = this.d;
                    arc arcVar = new arc() {
                        @Override
                        public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
                            cxc cxcVar2 = cxcVar;
                            int i4 = i3;
                            long j3 = j2;
                            e eVar = e.this;
                            m10 m10Var = new m10(cxcVar2, i4, j3, eVar, p88Var, (byte) 4);
                            int currentAccount = eVar.getCurrentAccount();
                            boolean[] zArr2 = qd5.a;
                            if (zArr2[currentAccount]) {
                                return;
                            }
                            zArr2[currentAccount] = true;
                            qd5.b(eVar, j, tL_inputCheckPasswordSRP, twoStepVerificationActivity, null, m10Var);
                        }
                    };
                    twoStepVerificationActivity.c0 = (byte) 1;
                    twoStepVerificationActivity.e0 = arcVar;
                    twoStepVerificationActivity.F0(new id5(T, twoStepVerificationActivity, (byte) 1));
                    return;
                }
                return;
        }
    }

    public ow0(boolean[] zArr, int i, long j, long j2, lw0 lw0Var) {
        this.e = zArr;
        this.c = i;
        this.b = j;
        this.d = j2;
        this.f = lw0Var;
    }
}
