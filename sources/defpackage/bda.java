package defpackage;

import android.content.Context;
import android.view.View;
public final class bda extends g38 {
    public final nmb c;
    public final Context d;
    public final eda e;

    public bda(eda edaVar, nmb nmbVar, Context context) {
        this.e = edaVar;
        this.c = nmbVar;
        this.d = context;
    }

    @Override
    public final void a(nsc nscVar, Object obj) {
        nscVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.G.size();
    }

    @Override
    public final Object e(nsc nscVar, int i) {
        eda edaVar = this.e;
        ada adaVar = new ada(this, this.c, this.d, edaVar.I, new hp9(this, (byte) 6));
        adaVar.setTag(Integer.valueOf(i));
        adaVar.setShadowDrawable(edaVar.s);
        adaVar.setPadding(0, bm.M(16.0f), 0, 0);
        adaVar.f(edaVar.E, (dda) edaVar.G.get(i));
        adaVar.setListBottomPadding(edaVar.d);
        nscVar.addView(adaVar);
        edaVar.H.add(adaVar);
        return adaVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
