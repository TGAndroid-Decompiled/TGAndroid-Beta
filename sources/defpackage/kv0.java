package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class kv0 implements re {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public kv0(long j, ubf ubfVar, int i, long j2, j38 j38Var) {
        this.b = j;
        this.e = ubfVar;
        this.c = i;
        this.d = j2;
        this.f = j38Var;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                hv0 hv0Var = (hv0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    ?? tLMethod = new TLMethod();
                    tLMethod.enabled = false;
                    int i2 = this.c;
                    tLMethod.bot = mk7.w1(i2).s1(this.b);
                    tLMethod.peer = mk7.w1(i2).n1(this.d);
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new wm(zArr, hv0Var, (byte) 7));
                    return;
                }
                return;
            default:
                final ubf ubfVar = (ubf) obj2;
                final j38 j38Var = (j38) obj;
                final e T = LaunchActivity.T();
                if (T != null) {
                    final TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    final long j = this.b;
                    final int i3 = this.c;
                    final long j2 = this.d;
                    y5f y5fVar = new y5f() {
                        @Override
                        public final void f(p5c p5cVar) {
                            ubf ubfVar2 = ubfVar;
                            int i4 = i3;
                            long j3 = j2;
                            e eVar = e.this;
                            v00 v00Var = new v00(ubfVar2, i4, j3, eVar, j38Var, (byte) 4);
                            int currentAccount = eVar.getCurrentAccount();
                            boolean[] zArr2 = l95.a;
                            if (zArr2[currentAccount]) {
                                return;
                            }
                            zArr2[currentAccount] = true;
                            l95.b(eVar, j, p5cVar, twoStepVerificationActivity, null, v00Var);
                        }
                    };
                    twoStepVerificationActivity.c0 = (byte) 1;
                    twoStepVerificationActivity.e0 = y5fVar;
                    twoStepVerificationActivity.F0(new d95(T, twoStepVerificationActivity, (byte) 1));
                    return;
                }
                return;
        }
    }

    public kv0(boolean[] zArr, int i, long j, long j2, hv0 hv0Var) {
        this.e = zArr;
        this.c = i;
        this.b = j;
        this.d = j2;
        this.f = hv0Var;
    }
}
