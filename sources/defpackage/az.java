package defpackage;

import android.os.Build;
public final class az extends yfd {
    public final hz g;

    public az(hz hzVar, ez ezVar) {
        super(ezVar);
        this.g = hzVar;
    }

    @Override
    public final void b(mgd mgdVar) {
        if ((mgdVar.a.c() & 8) != 0) {
            hz hzVar = this.g;
            hzVar.U = false;
            hzVar.b.removeCallbacks(hzVar.V);
        }
        super.b(mgdVar);
    }

    @Override
    public final void c(mgd mgdVar) {
        hz hzVar = this.g;
        yy yyVar = hzVar.V;
        ez ezVar = hzVar.b;
        if (Build.VERSION.SDK_INT >= 30 && (mgdVar.a.c() & 8) != 0) {
            hzVar.U = true;
            ezVar.removeCallbacks(yyVar);
            ezVar.postDelayed(yyVar, 150L);
        }
    }

    @Override
    public final awb e(mgd mgdVar, awb awbVar) {
        if ((mgdVar.a.c() & 8) != 0) {
            hz hzVar = this.g;
            hzVar.U = false;
            hzVar.b.removeCallbacks(hzVar.V);
        }
        super.e(mgdVar, awbVar);
        return awbVar;
    }
}
