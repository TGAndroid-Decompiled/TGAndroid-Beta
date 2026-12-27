package defpackage;

import android.content.Context;
import android.view.View;
public final class ima extends ib8 {
    public final ewb c;
    public final Context d;
    public final lma e;

    public ima(lma lmaVar, ewb ewbVar, Context context) {
        this.e = lmaVar;
        this.c = ewbVar;
        this.d = context;
    }

    @Override
    public final void a(poe poeVar, Object obj) {
        poeVar.removeView((View) obj);
        this.e.K.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.J.size();
    }

    @Override
    public final Object e(poe poeVar, int i) {
        lma lmaVar = this.e;
        hma hmaVar = new hma(this, this.c, this.d, lmaVar.L, new rx9(this, (byte) 6));
        hmaVar.setTag(Integer.valueOf(i));
        hmaVar.setShadowDrawable(lmaVar.s);
        hmaVar.setPadding(0, an.M(16.0f), 0, 0);
        hmaVar.f(lmaVar.H, (kma) lmaVar.J.get(i));
        hmaVar.setListBottomPadding(lmaVar.d);
        poeVar.addView(hmaVar);
        lmaVar.K.add(hmaVar);
        return hmaVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
