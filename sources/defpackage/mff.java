package defpackage;

import android.view.View;
public final class mff implements ze9, af9 {
    public final sff a;

    public mff(sff sffVar) {
        this.a = sffVar;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        sff sffVar = this.a;
        rff rffVar = sffVar.H;
        if (rffVar == null || rffVar.c()) {
            qff qffVar = (qff) view;
            if (i == sffVar.J && sffVar.H != null) {
                return;
            }
            x7f x7fVar = sffVar.p0;
            if (x7fVar != null && ((Boolean) x7fVar.h(Integer.valueOf(qffVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            sffVar.f(qffVar.a.a, i);
        }
    }

    @Override
    public final boolean f(int i, View view) {
        x7f x7fVar = this.a.b;
        if (x7fVar == null) {
            return false;
        }
        return ((Boolean) x7fVar.h(Integer.valueOf(((qff) view).a.a), view)).booleanValue();
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
