package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class fu0 implements ed {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public fu0(long j, twa twaVar, int i, long j2, y36 y36Var) {
        this.b = j;
        this.e = twaVar;
        this.c = i;
        this.d = j2;
        this.f = y36Var;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                cu0 cu0Var = (cu0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                    setcustomverification.enabled = false;
                    setcustomverification.flags |= 1;
                    int i2 = this.c;
                    setcustomverification.bot = fg7.s1(i2).o1(this.b);
                    setcustomverification.peer = fg7.s1(i2).j1(this.d);
                    ConnectionsManager.getInstance(i2).sendRequest(setcustomverification, new pl(zArr, cu0Var, (byte) 7));
                    return;
                }
                return;
            default:
                final twa twaVar = (twa) obj2;
                final y36 y36Var = (y36) obj;
                final e S = LaunchActivity.S();
                if (S != null) {
                    final TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    final long j = this.b;
                    final int i3 = this.c;
                    final long j2 = this.d;
                    ecc eccVar = new ecc() {
                        @Override
                        public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
                            twa twaVar2 = twaVar;
                            int i4 = i3;
                            long j3 = j2;
                            e eVar = e.this;
                            hz hzVar = new hz(twaVar2, i4, j3, eVar, y36Var, (byte) 4);
                            int currentAccount = eVar.getCurrentAccount();
                            boolean[] zArr2 = p45.a;
                            if (zArr2[currentAccount]) {
                                return;
                            }
                            zArr2[currentAccount] = true;
                            p45.b(eVar, j, tL_inputCheckPasswordSRP, twoStepVerificationActivity, null, hzVar);
                        }
                    };
                    twoStepVerificationActivity.a0 = (byte) 1;
                    twoStepVerificationActivity.c0 = eccVar;
                    twoStepVerificationActivity.w0(new f45(S, twoStepVerificationActivity, (byte) 1));
                    return;
                }
                return;
        }
    }

    public fu0(boolean[] zArr, int i, long j, long j2, cu0 cu0Var) {
        this.e = zArr;
        this.c = i;
        this.b = j;
        this.d = j2;
        this.f = cu0Var;
    }
}
