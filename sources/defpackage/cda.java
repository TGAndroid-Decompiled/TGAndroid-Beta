package defpackage;

import android.content.Context;
import android.view.View;
public final class cda extends h38 {
    public final qmb c;
    public final Context d;
    public final fda e;

    public cda(fda fdaVar, qmb qmbVar, Context context) {
        this.e = fdaVar;
        this.c = qmbVar;
        this.d = context;
    }

    @Override
    public final void a(psc pscVar, Object obj) {
        pscVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.G.size();
    }

    @Override
    public final Object e(psc pscVar, int i) {
        fda fdaVar = this.e;
        bda bdaVar = new bda(this, this.c, this.d, fdaVar.I, new ip9(this, (byte) 6));
        bdaVar.setTag(Integer.valueOf(i));
        bdaVar.setShadowDrawable(fdaVar.s);
        bdaVar.setPadding(0, bm.M(16.0f), 0, 0);
        bdaVar.f(fdaVar.E, (eda) fdaVar.G.get(i));
        bdaVar.setListBottomPadding(fdaVar.d);
        pscVar.addView(bdaVar);
        fdaVar.H.add(bdaVar);
        return bdaVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
