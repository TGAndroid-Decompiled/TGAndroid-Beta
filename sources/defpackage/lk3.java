package defpackage;

import android.text.TextUtils;
public final class lk3 implements Runnable {
    public final byte a = 0;
    public final long b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final Object f;
    public final Object h;

    public lk3(an3 an3Var, int i, long j, bxb bxbVar, boolean z, boolean z2) {
        this.f = an3Var;
        this.e = i;
        this.b = j;
        this.h = bxbVar;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ((an3) this.f).R4(this.e, this.b, (bxb) this.h, this.c, this.d);
                return;
            default:
                yua yuaVar = (yua) this.f;
                long j = this.b;
                boolean z = this.c;
                boolean z2 = this.d;
                String str = (String) this.h;
                int i = this.e;
                synchronized (yuaVar) {
                    if (j > yuaVar.e) {
                        yuaVar.e = j;
                        yuaVar.z().edit().putLong("simb_seq", yuaVar.e).commit();
                    }
                }
                yuaVar.R.i = yuaVar.j("login");
                if (z) {
                    if (z2 || yuaVar.q(yuaVar.a())) {
                        if (!TextUtils.equals(str, yuaVar.a())) {
                            i = -1;
                        }
                        yuaVar.Q = i;
                        yuaVar.M = z2;
                        yuaVar.u(null);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public lk3(yua yuaVar, long j, boolean z, boolean z2, String str, int i) {
        this.f = yuaVar;
        this.b = j;
        this.c = z;
        this.d = z2;
        this.h = str;
        this.e = i;
    }
}
