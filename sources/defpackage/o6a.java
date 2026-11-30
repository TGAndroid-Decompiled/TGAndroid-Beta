package defpackage;

import android.content.Context;
import android.view.View;
public final class o6a extends rw7 {
    public final cfb c;
    public final Context d;
    public final r6a e;

    public o6a(r6a r6aVar, cfb cfbVar, Context context) {
        this.e = r6aVar;
        this.c = cfbVar;
        this.d = context;
    }

    @Override
    public final void a(wkc wkcVar, Object obj) {
        wkcVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.G.size();
    }

    @Override
    public final Object e(wkc wkcVar, int i) {
        r6a r6aVar = this.e;
        n6a n6aVar = new n6a(this, this.c, this.d, r6aVar.I, new ak9(this, (byte) 5));
        n6aVar.setTag(Integer.valueOf(i));
        n6aVar.setShadowDrawable(r6aVar.s);
        n6aVar.setPadding(0, gl.M(16.0f), 0, 0);
        n6aVar.f(r6aVar.E, (q6a) r6aVar.G.get(i));
        n6aVar.setListBottomPadding(r6aVar.d);
        wkcVar.addView(n6aVar);
        r6aVar.H.add(n6aVar);
        return n6aVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
