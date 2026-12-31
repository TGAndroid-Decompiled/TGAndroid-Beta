package defpackage;

import android.os.Build;
public final class lz extends oag {
    public final tz g;

    public lz(tz tzVar, qz qzVar) {
        super(qzVar);
        this.g = tzVar;
    }

    @Override
    public final void b(bbg bbgVar) {
        if ((bbgVar.a.c() & 8) != 0) {
            tz tzVar = this.g;
            tzVar.X = false;
            tzVar.b.removeCallbacks(tzVar.Y);
        }
        super.b(bbgVar);
    }

    @Override
    public final void c(bbg bbgVar) {
        tz tzVar = this.g;
        jz jzVar = tzVar.Y;
        qz qzVar = tzVar.b;
        if (Build.VERSION.SDK_INT >= 30 && (bbgVar.a.c() & 8) != 0) {
            tzVar.X = true;
            qzVar.removeCallbacks(jzVar);
            qzVar.postDelayed(jzVar, 150L);
        }
    }

    @Override
    public final xc9 e(bbg bbgVar, xc9 xc9Var) {
        if ((bbgVar.a.c() & 8) != 0) {
            tz tzVar = this.g;
            tzVar.X = false;
            tzVar.b.removeCallbacks(tzVar.Y);
        }
        super.e(bbgVar, xc9Var);
        return xc9Var;
    }
}
