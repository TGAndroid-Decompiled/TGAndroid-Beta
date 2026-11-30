package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class pja extends ScrollSlidingTextTabStrip {
    public final sla q0;

    public pja(sla slaVar, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.q0 = slaVar;
    }

    @Override
    public final int e(int i) {
        return this.q0.c1(i);
    }
}
