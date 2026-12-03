package defpackage;

import android.content.Context;
import android.view.View;
public final class n9a extends sz7 {
    public final gib c;
    public final Context d;
    public final q9a e;

    public n9a(q9a q9aVar, gib gibVar, Context context) {
        this.e = q9aVar;
        this.c = gibVar;
        this.d = context;
    }

    @Override
    public final void a(foc focVar, Object obj) {
        focVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.G.size();
    }

    @Override
    public final Object e(foc focVar, int i) {
        q9a q9aVar = this.e;
        m9a m9aVar = new m9a(this, this.c, this.d, q9aVar.I, new an9(this, (byte) 5));
        m9aVar.setTag(Integer.valueOf(i));
        m9aVar.setShadowDrawable(q9aVar.s);
        m9aVar.setPadding(0, ol.M(16.0f), 0, 0);
        m9aVar.f(q9aVar.E, (p9a) q9aVar.G.get(i));
        m9aVar.setListBottomPadding(q9aVar.d);
        focVar.addView(m9aVar);
        q9aVar.H.add(m9aVar);
        return m9aVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
