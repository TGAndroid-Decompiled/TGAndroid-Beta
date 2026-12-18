package defpackage;

import android.os.Build;
public final class fz extends and {
    public final mz g;

    public fz(mz mzVar, jz jzVar) {
        super(jzVar);
        this.g = mzVar;
    }

    @Override
    public final void b(nnd nndVar) {
        if ((nndVar.a.c() & 8) != 0) {
            mz mzVar = this.g;
            mzVar.X = false;
            mzVar.b.removeCallbacks(mzVar.Y);
        }
        super.b(nndVar);
    }

    @Override
    public final void c(nnd nndVar) {
        mz mzVar = this.g;
        dz dzVar = mzVar.Y;
        jz jzVar = mzVar.b;
        if (Build.VERSION.SDK_INT >= 30 && (nndVar.a.c() & 8) != 0) {
            mzVar.X = true;
            jzVar.removeCallbacks(dzVar);
            jzVar.postDelayed(dzVar, 150L);
        }
    }

    @Override
    public final hsa e(nnd nndVar, hsa hsaVar) {
        if ((nndVar.a.c() & 8) != 0) {
            mz mzVar = this.g;
            mzVar.X = false;
            mzVar.b.removeCallbacks(mzVar.Y);
        }
        super.e(nndVar, hsaVar);
        return hsaVar;
    }
}
