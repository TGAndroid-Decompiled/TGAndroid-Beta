package defpackage;

import android.content.Context;
import android.view.View;
public final class hba extends h18 {
    public final dkb c;
    public final Context d;
    public final kba e;

    public hba(kba kbaVar, dkb dkbVar, Context context) {
        this.e = kbaVar;
        this.c = dkbVar;
        this.d = context;
    }

    @Override
    public final void a(cqc cqcVar, Object obj) {
        cqcVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.G.size();
    }

    @Override
    public final Object e(cqc cqcVar, int i) {
        kba kbaVar = this.e;
        gba gbaVar = new gba(this, this.c, this.d, kbaVar.I, new ax9(this, (byte) 4));
        gbaVar.setTag(Integer.valueOf(i));
        gbaVar.setShadowDrawable(kbaVar.s);
        gbaVar.setPadding(0, ul.M(16.0f), 0, 0);
        gbaVar.f(kbaVar.E, (jba) kbaVar.G.get(i));
        gbaVar.setListBottomPadding(kbaVar.d);
        cqcVar.addView(gbaVar);
        kbaVar.H.add(gbaVar);
        return gbaVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
