package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class kw0 implements ve {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public kw0(long j, qhe qheVar, int i, long j2, h98 h98Var) {
        this.b = j;
        this.e = qheVar;
        this.c = i;
        this.d = j2;
        this.f = h98Var;
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                hw0 hw0Var = (hw0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    ?? tLMethod = new TLMethod();
                    tLMethod.enabled = false;
                    int i2 = this.c;
                    tLMethod.bot = kq7.w1(i2).s1(this.b);
                    tLMethod.peer = kq7.w1(i2).n1(this.d);
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new jn(zArr, hw0Var, (byte) 7));
                    return;
                }
                return;
            default:
                final qhe qheVar = (qhe) obj2;
                final h98 h98Var = (h98) obj;
                final e T = LaunchActivity.T();
                if (T != null) {
                    final TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    final long j = this.b;
                    final int i3 = this.c;
                    final long j2 = this.d;
                    nbe nbeVar = new nbe() {
                        @Override
                        public final void e(d4c d4cVar) {
                            qhe qheVar2 = qheVar;
                            int i4 = i3;
                            long j3 = j2;
                            e eVar = e.this;
                            k10 k10Var = new k10(qheVar2, i4, j3, eVar, h98Var, (byte) 4);
                            int currentAccount = eVar.getCurrentAccount();
                            boolean[] zArr2 = nd5.a;
                            if (zArr2[currentAccount]) {
                                return;
                            }
                            zArr2[currentAccount] = true;
                            nd5.b(eVar, j, d4cVar, twoStepVerificationActivity, null, k10Var);
                        }
                    };
                    twoStepVerificationActivity.c0 = (byte) 1;
                    twoStepVerificationActivity.e0 = nbeVar;
                    twoStepVerificationActivity.F0(new fd5(T, twoStepVerificationActivity, (byte) 1));
                    return;
                }
                return;
        }
    }

    public kw0(boolean[] zArr, int i, long j, long j2, hw0 hw0Var) {
        this.e = zArr;
        this.c = i;
        this.b = j;
        this.d = j2;
        this.f = hw0Var;
    }
}
