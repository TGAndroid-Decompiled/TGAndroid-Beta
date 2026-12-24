package defpackage;

import android.os.Build;
public final class g00 extends ppd {
    public final o00 g;

    public g00(o00 o00Var, l00 l00Var) {
        super(l00Var);
        this.g = o00Var;
    }

    @Override
    public final void b(cqd cqdVar) {
        if ((cqdVar.a.c() & 8) != 0) {
            o00 o00Var = this.g;
            o00Var.X = false;
            o00Var.b.removeCallbacks(o00Var.Y);
        }
        super.b(cqdVar);
    }

    @Override
    public final void c(cqd cqdVar) {
        o00 o00Var = this.g;
        e00 e00Var = o00Var.Y;
        l00 l00Var = o00Var.b;
        if (Build.VERSION.SDK_INT >= 30 && (cqdVar.a.c() & 8) != 0) {
            o00Var.X = true;
            l00Var.removeCallbacks(e00Var);
            l00Var.postDelayed(e00Var, 150L);
        }
    }

    @Override
    public final e6b e(cqd cqdVar, e6b e6bVar) {
        if ((cqdVar.a.c() & 8) != 0) {
            o00 o00Var = this.g;
            o00Var.X = false;
            o00Var.b.removeCallbacks(o00Var.Y);
        }
        super.e(cqdVar, e6bVar);
        return e6bVar;
    }
}
