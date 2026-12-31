package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ip2 implements qi7, ni7 {
    public final int a;
    public final long b;
    public final boolean c;
    public final ss7 d;
    public final Object e;

    public ip2(bf bfVar, e eVar, int i, long j, boolean z) {
        this.d = bfVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void run(long j) {
        e eVar = (e) this.e;
        ((bf) this.d).dismiss();
        if (j == 0) {
            return;
        }
        gg7.w1(this.a).b3(-j, this.b, false, this.c, new f00(eVar, j, (byte) 1));
    }

    @Override
    public final void s(boolean z) {
        long j = this.b;
        boolean z2 = this.c;
        ((jl3) this.d).h4(this.a, j, (iqb) this.e, z2, z);
    }

    public ip2(jl3 jl3Var, int i, iqb iqbVar, long j, boolean z) {
        this.d = jl3Var;
        this.a = i;
        this.e = iqbVar;
        this.b = j;
        this.c = z;
    }
}
