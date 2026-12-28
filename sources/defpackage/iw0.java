package defpackage;

import android.os.Bundle;
public final class iw0 extends yv1 {
    public final byte je = 1;
    public boolean ke;
    public final qzc le;
    public final long me;
    public final Object ne;

    public iw0(Bundle bundle, qzc qzcVar, qzc[] qzcVarArr, long j) {
        super(bundle);
        this.le = qzcVar;
        this.ne = qzcVarArr;
        this.me = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        byte b = this.je;
        long j = this.me;
        Object obj = this.ne;
        qzc qzcVar = this.le;
        switch (b) {
            case 0:
                super.onBecomeFullyVisible();
                if (!this.ke) {
                    this.ke = true;
                    u41.b0(this).I(2131623990, ki6.a0(null, null, 2131751662, n6f.r(qzcVar)), nm.S2(ki6.a0(null, null, 2131751663, n6f.r(((hx0) obj).b0)), -1, 0, new tu(this, j, (byte) 3), null)).j();
                    return;
                }
                return;
            default:
                super.onBecomeFullyVisible();
                if (!this.ke) {
                    this.ke = true;
                    u41.b0(this).I(2131623990, ki6.a0(null, null, 2131751662, n6f.r(qzcVar)), nm.S2(ki6.a0(null, null, 2131751663, n6f.r(((qzc[]) obj)[0])), -1, 0, new tu(this, j, (byte) 18), null)).j();
                    return;
                }
                return;
        }
    }

    public iw0(hx0 hx0Var, Bundle bundle, qzc qzcVar, long j) {
        super(bundle);
        this.ne = hx0Var;
        this.le = qzcVar;
        this.me = j;
    }
}
