package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class bma extends ScrollSlidingTextTabStrip {
    public final eoa q0;

    public bma(eoa eoaVar, Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.q0 = eoaVar;
    }

    @Override
    public final int e(int i) {
        return this.q0.c1(i);
    }
}
