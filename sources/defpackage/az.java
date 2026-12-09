package defpackage;

import android.os.Build;
public final class az extends qad {
    public final iz g;

    public az(iz izVar, fz fzVar) {
        super(fzVar);
        this.g = izVar;
    }

    @Override
    public final void b(dbd dbdVar) {
        if ((dbdVar.a.c() & 8) != 0) {
            iz izVar = this.g;
            izVar.U = false;
            izVar.b.removeCallbacks(izVar.V);
        }
        super.b(dbdVar);
    }

    @Override
    public final void c(dbd dbdVar) {
        iz izVar = this.g;
        yy yyVar = izVar.V;
        fz fzVar = izVar.b;
        if (Build.VERSION.SDK_INT >= 30 && (dbdVar.a.c() & 8) != 0) {
            izVar.U = true;
            fzVar.removeCallbacks(yyVar);
            fzVar.postDelayed(yyVar, 150L);
        }
    }

    @Override
    public final yxa e(dbd dbdVar, yxa yxaVar) {
        if ((dbdVar.a.c() & 8) != 0) {
            iz izVar = this.g;
            izVar.U = false;
            izVar.b.removeCallbacks(izVar.V);
        }
        super.e(dbdVar, yxaVar);
        return yxaVar;
    }
}
