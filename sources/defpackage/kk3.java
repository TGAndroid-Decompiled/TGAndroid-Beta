package defpackage;

import android.text.TextUtils;
public final class kk3 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final Object f;
    public final Object h;

    public kk3(zm3 zm3Var, int i, long j, tub tubVar, boolean z, boolean z2) {
        this.f = zm3Var;
        this.e = i;
        this.b = j;
        this.h = tubVar;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ((zm3) this.f).R4(this.e, this.b, (tub) this.h, this.c, this.d);
                return;
            default:
                eta etaVar = (eta) this.f;
                long j = this.b;
                boolean z = this.c;
                boolean z2 = this.d;
                String str = (String) this.h;
                int i = this.e;
                synchronized (etaVar) {
                    if (j > etaVar.e) {
                        etaVar.e = j;
                        etaVar.z().edit().putLong("simb_seq", etaVar.e).commit();
                    }
                }
                etaVar.R.i = etaVar.j("login");
                if (z) {
                    if (z2 || etaVar.q(etaVar.a())) {
                        if (!TextUtils.equals(str, etaVar.a())) {
                            i = -1;
                        }
                        etaVar.Q = i;
                        etaVar.M = z2;
                        etaVar.u(null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public kk3(eta etaVar, long j, boolean z, boolean z2, String str, int i) {
        this.f = etaVar;
        this.b = j;
        this.c = z;
        this.d = z2;
        this.h = str;
        this.e = i;
    }
}
