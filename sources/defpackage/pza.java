package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class pza extends ScrollSlidingTextTabStrip {
    public final s1b u0;

    public pza(s1b s1bVar, Context context, krd krdVar) {
        super(context, krdVar);
        this.u0 = s1bVar;
    }

    @Override
    public final int f(int i) {
        return this.u0.i1(i);
    }
}
