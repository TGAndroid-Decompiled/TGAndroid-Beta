package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class pma extends ScrollSlidingTextTabStrip {
    public final toa q0;

    public pma(toa toaVar, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.q0 = toaVar;
    }

    @Override
    public final int e(int i) {
        return this.q0.c1(i);
    }
}
