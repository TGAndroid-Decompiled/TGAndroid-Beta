package defpackage;

import android.media.MediaFormat;
public final class p84 implements tkc, ql8 {
    public tkc a;
    public p84 b;

    public final void a() {
        p84 p84Var = this.b;
        if (p84Var != null) {
            p84Var.a();
        }
    }

    @Override
    public final void b(long j, long j2, cr4 cr4Var, MediaFormat mediaFormat) {
        tkc tkcVar = this.a;
        if (tkcVar != null) {
            tkcVar.b(j, j2, cr4Var, mediaFormat);
        }
    }

    public final void c() {
        p84 p84Var = this.b;
        if (p84Var != null) {
            p84Var.c();
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i != 7) {
            if (i != 8) {
                if (i != 10000 || obj == null) {
                    return;
                }
                qkc.c();
                return;
            }
            this.b = (p84) obj;
            return;
        }
        this.a = (tkc) obj;
    }
}
