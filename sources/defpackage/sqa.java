package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class sqa extends ScrollSlidingTextTabStrip {
    public final nsa u0;

    public sqa(nsa nsaVar, Context context, ule uleVar) {
        super(context, uleVar);
        this.u0 = nsaVar;
    }

    @Override
    public final int f(int i) {
        return this.u0.j1(i);
    }
}
