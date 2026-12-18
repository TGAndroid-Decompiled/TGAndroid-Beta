package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class hya extends ScrollSlidingTextTabStrip {
    public final m0b u0;

    public hya(m0b m0bVar, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.u0 = m0bVar;
    }

    @Override
    public final int f(int i) {
        return this.u0.h1(i);
    }
}
