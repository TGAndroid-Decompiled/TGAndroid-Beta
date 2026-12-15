package defpackage;

import android.os.Build;
public final class az extends lcd {
    public final hz g;

    public az(hz hzVar, ez ezVar) {
        super(ezVar);
        this.g = hzVar;
    }

    @Override
    public final void b(ycd ycdVar) {
        if ((ycdVar.a.c() & 8) != 0) {
            hz hzVar = this.g;
            hzVar.U = false;
            hzVar.b.removeCallbacks(hzVar.V);
        }
        super.b(ycdVar);
    }

    @Override
    public final void c(ycd ycdVar) {
        hz hzVar = this.g;
        yy yyVar = hzVar.V;
        ez ezVar = hzVar.b;
        if (Build.VERSION.SDK_INT >= 30 && (ycdVar.a.c() & 8) != 0) {
            hzVar.U = true;
            ezVar.removeCallbacks(yyVar);
            ezVar.postDelayed(yyVar, 150L);
        }
    }

    @Override
    public final eza e(ycd ycdVar, eza ezaVar) {
        if ((ycdVar.a.c() & 8) != 0) {
            hz hzVar = this.g;
            hzVar.U = false;
            hzVar.b.removeCallbacks(hzVar.V);
        }
        super.e(ycdVar, ezaVar);
        return ezaVar;
    }
}
