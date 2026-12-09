package defpackage;

import android.content.Context;
import android.view.View;
public final class bca extends m28 {
    public final zkb c;
    public final Context d;
    public final eca e;

    public bca(eca ecaVar, zkb zkbVar, Context context) {
        this.e = ecaVar;
        this.c = zkbVar;
        this.d = context;
    }

    @Override
    public final void a(wqc wqcVar, Object obj) {
        wqcVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.G.size();
    }

    @Override
    public final Object e(wqc wqcVar, int i) {
        eca ecaVar = this.e;
        aca acaVar = new aca(this, this.c, this.d, ecaVar.I, new xx9(this, (byte) 4));
        acaVar.setTag(Integer.valueOf(i));
        acaVar.setShadowDrawable(ecaVar.s);
        acaVar.setPadding(0, bm.M(16.0f), 0, 0);
        acaVar.f(ecaVar.E, (dca) ecaVar.G.get(i));
        acaVar.setListBottomPadding(ecaVar.d);
        wqcVar.addView(acaVar);
        ecaVar.H.add(acaVar);
        return acaVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
