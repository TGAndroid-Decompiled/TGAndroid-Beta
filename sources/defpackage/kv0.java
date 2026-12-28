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

    public kv0(long j, d8f d8fVar, int i, long j2, r18 r18Var) {
        this.b = j;
        this.e = d8fVar;
        this.c = i;
        this.d = j2;
        this.f = r18Var;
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
                    tLMethod.bot = gj7.w1(i2).s1(this.b);
                    tLMethod.peer = gj7.w1(i2).n1(this.d);
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new wm(zArr, hv0Var, (byte) 7));
                    return;
                }
                return;
            default:
                final d8f d8fVar = (d8f) obj2;
                final r18 r18Var = (r18) obj;
                final e T = LaunchActivity.T();
                if (T != null) {
                    final TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    final long j = this.b;
                    final int i3 = this.c;
                    final long j2 = this.d;
                    g2f g2fVar = new g2f() {
                        @Override
                        public final void f(y2c y2cVar) {
                            d8f d8fVar2 = d8fVar;
                            int i4 = i3;
                            long j3 = j2;
                            e eVar = e.this;
                            v00 v00Var = new v00(d8fVar2, i4, j3, eVar, r18Var, (byte) 4);
                            int currentAccount = eVar.getCurrentAccount();
                            boolean[] zArr2 = k95.a;
                            if (zArr2[currentAccount]) {
                                return;
                            }
                            zArr2[currentAccount] = true;
                            k95.b(eVar, j, y2cVar, twoStepVerificationActivity, null, v00Var);
                        }
                    };
                    twoStepVerificationActivity.c0 = (byte) 1;
                    twoStepVerificationActivity.e0 = g2fVar;
                    twoStepVerificationActivity.F0(new c95(T, twoStepVerificationActivity, (byte) 1));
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
