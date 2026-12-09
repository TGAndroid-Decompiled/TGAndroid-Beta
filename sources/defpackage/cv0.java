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

    public cv0(long j, g0b g0bVar, int i, long j2, o66 o66Var) {
        this.b = j;
        this.e = g0bVar;
        this.c = i;
        this.d = j2;
        this.f = o66Var;
    }

    @Override
    public final void m(de deVar, int i) {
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
                    setcustomverification.bot = xi7.s1(i2).o1(this.b);
                    setcustomverification.peer = xi7.s1(i2).j1(this.d);
                    ConnectionsManager.getInstance(i2).sendRequest(setcustomverification, new km(zArr, zu0Var, (byte) 7));
                    return;
                }
                return;
            default:
                final g0b g0bVar = (g0b) obj2;
                final o66 o66Var = (o66) obj;
                final e S = LaunchActivity.S();
                if (S != null) {
                    final TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    final long j = this.b;
                    final int i3 = this.c;
                    final long j2 = this.d;
                    rfc rfcVar = new rfc() {
                        @Override
                        public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
                            g0b g0bVar2 = g0bVar;
                            int i4 = i3;
                            long j3 = j2;
                            e eVar = e.this;
                            g00 g00Var = new g00(g0bVar2, i4, j3, eVar, o66Var, (byte) 4);
                            int currentAccount = eVar.getCurrentAccount();
                            boolean[] zArr2 = c75.a;
                            if (zArr2[currentAccount]) {
                                return;
                            }
                            zArr2[currentAccount] = true;
                            c75.b(eVar, j, tL_inputCheckPasswordSRP, twoStepVerificationActivity, null, g00Var);
                        }
                    };
                    twoStepVerificationActivity.a0 = (byte) 1;
                    twoStepVerificationActivity.c0 = rfcVar;
                    twoStepVerificationActivity.x0(new s65(S, twoStepVerificationActivity, (byte) 1));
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
