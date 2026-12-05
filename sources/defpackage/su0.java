package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class su0 implements nd {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public su0(long j, bza bzaVar, int i, long j2, c56 c56Var) {
        this.b = j;
        this.e = bzaVar;
        this.c = i;
        this.d = j2;
        this.f = c56Var;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                pu0 pu0Var = (pu0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                    setcustomverification.enabled = false;
                    setcustomverification.flags |= 1;
                    int i2 = this.c;
                    setcustomverification.bot = kh7.s1(i2).o1(this.b);
                    setcustomverification.peer = kh7.s1(i2).j1(this.d);
                    ConnectionsManager.getInstance(i2).sendRequest(setcustomverification, new yl(zArr, pu0Var, (byte) 7));
                    return;
                }
                return;
            default:
                final bza bzaVar = (bza) obj2;
                final c56 c56Var = (c56) obj;
                final e S = LaunchActivity.S();
                if (S != null) {
                    final TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    final long j = this.b;
                    final int i3 = this.c;
                    final long j2 = this.d;
                    qec qecVar = new qec() {
                        @Override
                        public final void j(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
                            bza bzaVar2 = bzaVar;
                            int i4 = i3;
                            long j3 = j2;
                            e eVar = e.this;
                            vz vzVar = new vz(bzaVar2, i4, j3, eVar, c56Var, (byte) 4);
                            int currentAccount = eVar.getCurrentAccount();
                            boolean[] zArr2 = s55.a;
                            if (zArr2[currentAccount]) {
                                return;
                            }
                            zArr2[currentAccount] = true;
                            s55.b(eVar, j, tL_inputCheckPasswordSRP, twoStepVerificationActivity, null, vzVar);
                        }
                    };
                    twoStepVerificationActivity.a0 = (byte) 1;
                    twoStepVerificationActivity.c0 = qecVar;
                    twoStepVerificationActivity.x0(new i55(S, twoStepVerificationActivity, (byte) 1));
                    return;
                }
                return;
        }
    }

    public su0(boolean[] zArr, int i, long j, long j2, pu0 pu0Var) {
        this.e = zArr;
        this.c = i;
        this.b = j;
        this.d = j2;
        this.f = pu0Var;
    }
}
