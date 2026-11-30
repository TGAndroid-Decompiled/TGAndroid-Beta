package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class tt0 implements ed {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public tt0(long j, hua huaVar, int i, long j2, x16 x16Var) {
        this.b = j;
        this.e = huaVar;
        this.c = i;
        this.d = j2;
        this.f = x16Var;
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                qt0 qt0Var = (qt0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                    setcustomverification.enabled = false;
                    setcustomverification.flags |= 1;
                    int i2 = this.c;
                    setcustomverification.bot = ce7.s1(i2).o1(this.b);
                    setcustomverification.peer = ce7.s1(i2).j1(this.d);
                    ConnectionsManager.getInstance(i2).sendRequest(setcustomverification, new pl(zArr, qt0Var, (byte) 7));
                    return;
                }
                return;
            default:
                final hua huaVar = (hua) obj2;
                final x16 x16Var = (x16) obj;
                final e S = LaunchActivity.S();
                if (S != null) {
                    final TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    final long j = this.b;
                    final int i3 = this.c;
                    final long j2 = this.d;
                    s9c s9cVar = new s9c() {
                        @Override
                        public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
                            hua huaVar2 = huaVar;
                            int i4 = i3;
                            long j3 = j2;
                            e eVar = e.this;
                            vy vyVar = new vy(huaVar2, i4, j3, eVar, x16Var, (byte) 4);
                            int currentAccount = eVar.getCurrentAccount();
                            boolean[] zArr2 = w25.a;
                            if (zArr2[currentAccount]) {
                                return;
                            }
                            zArr2[currentAccount] = true;
                            w25.b(eVar, j, tL_inputCheckPasswordSRP, twoStepVerificationActivity, null, vyVar);
                        }
                    };
                    twoStepVerificationActivity.a0 = (byte) 1;
                    twoStepVerificationActivity.c0 = s9cVar;
                    twoStepVerificationActivity.w0(new m25(S, twoStepVerificationActivity, (byte) 1));
                    return;
                }
                return;
        }
    }

    public tt0(boolean[] zArr, int i, long j, long j2, qt0 qt0Var) {
        this.e = zArr;
        this.c = i;
        this.b = j;
        this.d = j2;
        this.f = qt0Var;
    }
}
