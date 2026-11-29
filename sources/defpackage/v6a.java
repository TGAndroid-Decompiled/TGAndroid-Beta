package defpackage;

import android.content.Context;
import android.view.View;
public final class v6a extends bx7 {
    public final lfb c;
    public final Context d;
    public final y6a e;

    public v6a(y6a y6aVar, lfb lfbVar, Context context) {
        this.e = y6aVar;
        this.c = lfbVar;
        this.d = context;
    }

    @Override
    public final void a(hlc hlcVar, Object obj) {
        hlcVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.G.size();
    }

    @Override
    public final Object e(hlc hlcVar, int i) {
        y6a y6aVar = this.e;
        u6a u6aVar = new u6a(this, this.c, this.d, y6aVar.I, new kk9(this, (byte) 5));
        u6aVar.setTag(Integer.valueOf(i));
        u6aVar.setShadowDrawable(y6aVar.s);
        u6aVar.setPadding(0, hm.L(16.0f), 0, 0);
        u6aVar.f(y6aVar.E, (x6a) y6aVar.G.get(i));
        u6aVar.setListBottomPadding(y6aVar.d);
        hlcVar.addView(u6aVar);
        y6aVar.H.add(u6aVar);
        return u6aVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
