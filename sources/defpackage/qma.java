package defpackage;

import android.content.Context;
import android.view.View;
public final class qma extends mb8 {
    public final lwb c;
    public final Context d;
    public final tma e;

    public qma(tma tmaVar, lwb lwbVar, Context context) {
        this.e = tmaVar;
        this.c = lwbVar;
        this.d = context;
    }

    @Override
    public final void a(j5d j5dVar, Object obj) {
        j5dVar.removeView((View) obj);
        this.e.K.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.J.size();
    }

    @Override
    public final Object e(j5d j5dVar, int i) {
        tma tmaVar = this.e;
        pma pmaVar = new pma(this, this.c, this.d, tmaVar.L, new fz9(this, (byte) 5));
        pmaVar.setTag(Integer.valueOf(i));
        pmaVar.setShadowDrawable(tmaVar.s);
        pmaVar.setPadding(0, cn.M(16.0f), 0, 0);
        pmaVar.f(tmaVar.H, (sma) tmaVar.J.get(i));
        pmaVar.setListBottomPadding(tmaVar.d);
        j5dVar.addView(pmaVar);
        tmaVar.K.add(pmaVar);
        return pmaVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
