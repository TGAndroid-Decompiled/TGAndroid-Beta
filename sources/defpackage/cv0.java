package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class cv0 implements ud {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public cv0(long j, zza zzaVar, int i, long j2, c66 c66Var) {
        this.b = j;
        this.e = zzaVar;
        this.c = i;
        this.d = j2;
        this.f = c66Var;
    }

    @Override
    public final void p(ce ceVar, int i) {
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
                    setcustomverification.bot = li7.s1(i2).o1(this.b);
                    setcustomverification.peer = li7.s1(i2).j1(this.d);
                    ConnectionsManager.getInstance(i2).sendRequest(setcustomverification, new jm(zArr, zu0Var, (byte) 7));
                    return;
                }
                return;
            default:
                final zza zzaVar = (zza) obj2;
                final c66 c66Var = (c66) obj;
                final e S = LaunchActivity.S();
                if (S != null) {
                    final TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    final long j = this.b;
                    final int i3 = this.c;
                    final long j2 = this.d;
                    jfc jfcVar = new jfc() {
                        @Override
                        public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
                            zza zzaVar2 = zzaVar;
                            int i4 = i3;
                            long j3 = j2;
                            e eVar = e.this;
                            f00 f00Var = new f00(zzaVar2, i4, j3, eVar, c66Var, (byte) 4);
                            int currentAccount = eVar.getCurrentAccount();
                            boolean[] zArr2 = c75.a;
                            if (zArr2[currentAccount]) {
                                return;
                            }
                            zArr2[currentAccount] = true;
                            c75.b(eVar, j, tL_inputCheckPasswordSRP, twoStepVerificationActivity, null, f00Var);
                        }
                    };
                    twoStepVerificationActivity.Z = (byte) 1;
                    twoStepVerificationActivity.b0 = jfcVar;
                    twoStepVerificationActivity.y0(new s65(S, twoStepVerificationActivity, (byte) 1));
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
