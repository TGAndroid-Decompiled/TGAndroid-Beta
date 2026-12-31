package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class eka extends ScrollSlidingTextTabStrip {
    public final tla u0;

    public eka(tla tlaVar, Context context, wue wueVar) {
        super(context, wueVar);
        this.u0 = tlaVar;
    }

    @Override
    public final int f(int i) {
        return this.u0.j1(i);
    }
}
