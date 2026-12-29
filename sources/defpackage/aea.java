package defpackage;

import android.content.Context;
import android.view.View;
public final class aea extends i58 {
    public final lmb c;
    public final Context d;
    public final dea e;

    public aea(dea deaVar, lmb lmbVar, Context context) {
        this.e = deaVar;
        this.c = lmbVar;
        this.d = context;
    }

    @Override
    public final void a(ajf ajfVar, Object obj) {
        ajfVar.removeView((View) obj);
        this.e.K.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.J.size();
    }

    @Override
    public final Object e(ajf ajfVar, int i) {
        dea deaVar = this.e;
        zda zdaVar = new zda(this, this.c, this.d, deaVar.L, new fq9(this, (byte) 6));
        zdaVar.setTag(Integer.valueOf(i));
        zdaVar.setShadowDrawable(deaVar.s);
        zdaVar.setPadding(0, nm.M(16.0f), 0, 0);
        zdaVar.f(deaVar.H, (cea) deaVar.J.get(i));
        zdaVar.setListBottomPadding(deaVar.d);
        ajfVar.addView(zdaVar);
        deaVar.K.add(zdaVar);
        return zdaVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
