package defpackage;

import android.os.Build;
public final class e00 extends u8f {
    public final m00 g;

    public e00(m00 m00Var, j00 j00Var) {
        super(j00Var);
        this.g = m00Var;
    }

    @Override
    public final void b(h9f h9fVar) {
        if ((h9fVar.a.c() & 8) != 0) {
            m00 m00Var = this.g;
            m00Var.X = false;
            m00Var.b.removeCallbacks(m00Var.Y);
        }
        super.b(h9fVar);
    }

    @Override
    public final void c(h9f h9fVar) {
        m00 m00Var = this.g;
        c00 c00Var = m00Var.Y;
        j00 j00Var = m00Var.b;
        if (Build.VERSION.SDK_INT >= 30 && (h9fVar.a.c() & 8) != 0) {
            m00Var.X = true;
            j00Var.removeCallbacks(c00Var);
            j00Var.postDelayed(c00Var, 150L);
        }
    }

    @Override
    public final x5b e(h9f h9fVar, x5b x5bVar) {
        if ((h9fVar.a.c() & 8) != 0) {
            m00 m00Var = this.g;
            m00Var.X = false;
            m00Var.b.removeCallbacks(m00Var.Y);
        }
        super.e(h9fVar, x5bVar);
        return x5bVar;
    }
}
