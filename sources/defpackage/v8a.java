package defpackage;

import android.content.Context;
import android.view.View;
public final class v8a extends zy7 {
    public final khb c;
    public final Context d;
    public final y8a e;

    public v8a(y8a y8aVar, khb khbVar, Context context) {
        this.e = y8aVar;
        this.c = khbVar;
        this.d = context;
    }

    @Override
    public final void a(enc encVar, Object obj) {
        encVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.G.size();
    }

    @Override
    public final Object e(enc encVar, int i) {
        y8a y8aVar = this.e;
        u8a u8aVar = new u8a(this, this.c, this.d, y8aVar.I, new hm9(this, (byte) 5));
        u8aVar.setTag(Integer.valueOf(i));
        u8aVar.setShadowDrawable(y8aVar.s);
        u8aVar.setPadding(0, gl.M(16.0f), 0, 0);
        u8aVar.f(y8aVar.E, (x8a) y8aVar.G.get(i));
        u8aVar.setListBottomPadding(y8aVar.d);
        encVar.addView(u8aVar);
        y8aVar.H.add(u8aVar);
        return u8aVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
