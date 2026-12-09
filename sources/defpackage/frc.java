package defpackage;

import android.view.View;
public final class frc implements we9, xe9 {
    public final lrc a;

    public frc(lrc lrcVar) {
        this.a = lrcVar;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        lrc lrcVar = this.a;
        krc krcVar = lrcVar.E;
        if (krcVar == null || krcVar.b()) {
            jrc jrcVar = (jrc) view;
            if (i == lrcVar.G && lrcVar.E != null) {
                return;
            }
            alc alcVar = lrcVar.m0;
            if (alcVar != null && ((Boolean) alcVar.g(Integer.valueOf(jrcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            lrcVar.e(jrcVar.a.a, i);
        }
    }

    @Override
    public final boolean d(int i, View view) {
        alc alcVar = this.a.b;
        if (alcVar == null) {
            return false;
        }
        return ((Boolean) alcVar.g(Integer.valueOf(((jrc) view).a.a), view)).booleanValue();
    }

    @Override
    public final boolean p0(View view) {
        return false;
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
