package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ru0 implements md {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public ru0(long j, nxa nxaVar, int i, long j2, s46 s46Var) {
        this.b = j;
        this.e = nxaVar;
        this.c = i;
        this.d = j2;
        this.f = s46Var;
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                ou0 ou0Var = (ou0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                    setcustomverification.enabled = false;
                    setcustomverification.flags |= 1;
                    int i2 = this.c;
                    setcustomverification.bot = zg7.s1(i2).o1(this.b);
                    setcustomverification.peer = zg7.s1(i2).j1(this.d);
                    ConnectionsManager.getInstance(i2).sendRequest(setcustomverification, new xl(zArr, ou0Var, (byte) 7));
                    return;
                }
                return;
            default:
                final nxa nxaVar = (nxa) obj2;
                final s46 s46Var = (s46) obj;
                final e S = LaunchActivity.S();
                if (S != null) {
                    final TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    final long j = this.b;
                    final int i3 = this.c;
                    final long j2 = this.d;
                    bdc bdcVar = new bdc() {
                        @Override
                        public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
                            nxa nxaVar2 = nxaVar;
                            int i4 = i3;
                            long j3 = j2;
                            e eVar = e.this;
                            uz uzVar = new uz(nxaVar2, i4, j3, eVar, s46Var, (byte) 4);
                            int currentAccount = eVar.getCurrentAccount();
                            boolean[] zArr2 = j55.a;
                            if (zArr2[currentAccount]) {
                                return;
                            }
                            zArr2[currentAccount] = true;
                            j55.b(eVar, j, tL_inputCheckPasswordSRP, twoStepVerificationActivity, null, uzVar);
                        }
                    };
                    twoStepVerificationActivity.a0 = (byte) 1;
                    twoStepVerificationActivity.c0 = bdcVar;
                    twoStepVerificationActivity.x0(new z45(S, twoStepVerificationActivity, (byte) 1));
                    return;
                }
                return;
        }
    }

    public ru0(boolean[] zArr, int i, long j, long j2, ou0 ou0Var) {
        this.e = zArr;
        this.c = i;
        this.b = j;
        this.d = j2;
        this.f = ou0Var;
    }
}
