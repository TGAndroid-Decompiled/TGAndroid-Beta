package defpackage;

import android.content.Context;
import android.view.View;
public final class uba extends b28 {
    public final ukb c;
    public final Context d;
    public final xba e;

    public uba(xba xbaVar, ukb ukbVar, Context context) {
        this.e = xbaVar;
        this.c = ukbVar;
        this.d = context;
    }

    @Override
    public final void a(mqc mqcVar, Object obj) {
        mqcVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.G.size();
    }

    @Override
    public final Object e(mqc mqcVar, int i) {
        xba xbaVar = this.e;
        tba tbaVar = new tba(this, this.c, this.d, xbaVar.I, new ox9(this, (byte) 4));
        tbaVar.setTag(Integer.valueOf(i));
        tbaVar.setShadowDrawable(xbaVar.s);
        tbaVar.setPadding(0, am.M(16.0f), 0, 0);
        tbaVar.f(xbaVar.E, (wba) xbaVar.G.get(i));
        tbaVar.setListBottomPadding(xbaVar.d);
        mqcVar.addView(tbaVar);
        xbaVar.H.add(tbaVar);
        return tbaVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
