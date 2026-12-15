package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class cv0 implements vd {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public cv0(long j, xmc xmcVar, int i, long j2, j18 j18Var) {
        this.b = j;
        this.e = xmcVar;
        this.c = i;
        this.d = j2;
        this.f = j18Var;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                zu0 zu0Var = (zu0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                    setcustomverification.enabled = false;
                    setcustomverification.flags |= 1;
                    int i2 = this.c;
                    setcustomverification.bot = lj7.s1(i2).o1(this.b);
                    setcustomverification.peer = lj7.s1(i2).j1(this.d);
                    ConnectionsManager.getInstance(i2).sendRequest(setcustomverification, new km(zArr, zu0Var, (byte) 7));
                    return;
                }
                return;
            default:
                final xmc xmcVar = (xmc) obj2;
                final j18 j18Var = (j18) obj;
                final e S = LaunchActivity.S();
                if (S != null) {
                    final TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    final long j = this.b;
                    final int i3 = this.c;
                    final long j2 = this.d;
                    jhc jhcVar = new jhc() {
                        @Override
                        public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
                            xmc xmcVar2 = xmcVar;
                            int i4 = i3;
                            long j3 = j2;
                            e eVar = e.this;
                            g00 g00Var = new g00(xmcVar2, i4, j3, eVar, j18Var, (byte) 4);
                            int currentAccount = eVar.getCurrentAccount();
                            boolean[] zArr2 = u75.a;
                            if (zArr2[currentAccount]) {
                                return;
                            }
                            zArr2[currentAccount] = true;
                            u75.b(eVar, j, tL_inputCheckPasswordSRP, twoStepVerificationActivity, null, g00Var);
                        }
                    };
                    twoStepVerificationActivity.Z = (byte) 1;
                    twoStepVerificationActivity.b0 = jhcVar;
                    twoStepVerificationActivity.y0(new k75(S, twoStepVerificationActivity, (byte) 1));
                    return;
                }
                return;
        }
    }

    public cv0(boolean[] zArr, int i, long j, long j2, zu0 zu0Var) {
        this.e = zArr;
        this.c = i;
        this.b = j;
        this.d = j2;
        this.f = zu0Var;
    }
}
