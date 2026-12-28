package defpackage;

import android.content.Context;
import android.view.View;
public final class gca extends p38 {
    public final qkb c;
    public final Context d;
    public final jca e;

    public gca(jca jcaVar, qkb qkbVar, Context context) {
        this.e = jcaVar;
        this.c = qkbVar;
        this.d = context;
    }

    @Override
    public final void a(dff dffVar, Object obj) {
        dffVar.removeView((View) obj);
        this.e.K.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.J.size();
    }

    @Override
    public final Object e(dff dffVar, int i) {
        jca jcaVar = this.e;
        fca fcaVar = new fca(this, this.c, this.d, jcaVar.L, new mo9(this, (byte) 6));
        fcaVar.setTag(Integer.valueOf(i));
        fcaVar.setShadowDrawable(jcaVar.s);
        fcaVar.setPadding(0, nm.M(16.0f), 0, 0);
        fcaVar.f(jcaVar.H, (ica) jcaVar.J.get(i));
        fcaVar.setListBottomPadding(jcaVar.d);
        dffVar.addView(fcaVar);
        jcaVar.K.add(fcaVar);
        return fcaVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
