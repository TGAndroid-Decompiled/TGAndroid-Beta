package defpackage;

import android.content.Context;
import android.view.View;
public final class afa extends y48 {
    public final qob c;
    public final Context d;
    public final dfa e;

    public afa(dfa dfaVar, qob qobVar, Context context) {
        this.e = dfaVar;
        this.c = qobVar;
        this.d = context;
    }

    @Override
    public final void a(yvc yvcVar, Object obj) {
        yvcVar.removeView((View) obj);
        this.e.H.remove(obj);
    }

    @Override
    public final int b() {
        return this.e.G.size();
    }

    @Override
    public final Object e(yvc yvcVar, int i) {
        dfa dfaVar = this.e;
        zea zeaVar = new zea(this, this.c, this.d, dfaVar.I, new gr9(this, (byte) 6));
        zeaVar.setTag(Integer.valueOf(i));
        zeaVar.setShadowDrawable(dfaVar.s);
        zeaVar.setPadding(0, bm.M(16.0f), 0, 0);
        zeaVar.f(dfaVar.E, (cfa) dfaVar.G.get(i));
        zeaVar.setListBottomPadding(dfaVar.d);
        yvcVar.addView(zeaVar);
        dfaVar.H.add(zeaVar);
        return zeaVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
