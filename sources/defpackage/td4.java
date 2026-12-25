package defpackage;

import android.media.MediaFormat;
public final class td4 implements izc, mw8 {
    public izc a;
    public td4 b;

    @Override
    public final void a(long j, long j2, gx4 gx4Var, MediaFormat mediaFormat) {
        izc izcVar = this.a;
        if (izcVar != null) {
            izcVar.a(j, j2, gx4Var, mediaFormat);
        }
    }

    public final void b() {
        td4 td4Var = this.b;
        if (td4Var != null) {
            td4Var.b();
        }
    }

    public final void c() {
        td4 td4Var = this.b;
        if (td4Var != null) {
            td4Var.c();
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i != 7) {
            if (i != 8) {
                if (i != 10000 || obj == null) {
                    return;
                }
                qac.n();
                return;
            }
            this.b = (td4) obj;
            return;
        }
        this.a = (izc) obj;
    }
}
