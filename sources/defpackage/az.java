package defpackage;

import android.os.Build;
public final class az extends ncd {
    public final hz g;

    public az(hz hzVar, ez ezVar) {
        super(ezVar);
        this.g = hzVar;
    }

    @Override
    public final void b(add addVar) {
        if ((addVar.a.c() & 8) != 0) {
            hz hzVar = this.g;
            hzVar.U = false;
            hzVar.b.removeCallbacks(hzVar.V);
        }
        super.b(addVar);
    }

    @Override
    public final void c(add addVar) {
        hz hzVar = this.g;
        yy yyVar = hzVar.V;
        ez ezVar = hzVar.b;
        if (Build.VERSION.SDK_INT >= 30 && (addVar.a.c() & 8) != 0) {
            hzVar.U = true;
            ezVar.removeCallbacks(yyVar);
            ezVar.postDelayed(yyVar, 150L);
        }
    }

    @Override
    public final fza e(add addVar, fza fzaVar) {
        if ((addVar.a.c() & 8) != 0) {
            hz hzVar = this.g;
            hzVar.U = false;
            hzVar.b.removeCallbacks(hzVar.V);
        }
        super.e(addVar, fzaVar);
        return fzaVar;
    }
}
