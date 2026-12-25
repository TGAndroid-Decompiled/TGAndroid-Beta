package defpackage;

import android.content.Context;
import android.view.View;
public final class qla extends na8 {
    public final nvb c;
    public final Context d;
    public final tla e;

    public qla(tla tlaVar, nvb nvbVar, Context context) {
        this.e = tlaVar;
        this.c = nvbVar;
        this.d = context;
    }

    @Override
    public final void a(y3d y3dVar, Object obj) {
        y3dVar.removeView((View) obj);
        this.e.K.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.J.size();
    }

    @Override
    public final Object e(y3d y3dVar, int i) {
        tla tlaVar = this.e;
        pla plaVar = new pla(this, this.c, this.d, tlaVar.L, new yw9(this, (byte) 6));
        plaVar.setTag(Integer.valueOf(i));
        plaVar.setShadowDrawable(tlaVar.s);
        plaVar.setPadding(0, cn.M(16.0f), 0, 0);
        plaVar.f(tlaVar.H, (sla) tlaVar.J.get(i));
        plaVar.setListBottomPadding(tlaVar.d);
        y3dVar.addView(plaVar);
        tlaVar.K.add(plaVar);
        return plaVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
