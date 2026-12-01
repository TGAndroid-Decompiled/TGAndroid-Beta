package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class bma extends ScrollSlidingTextTabStrip {
    public final foa q0;

    public bma(foa foaVar, Context context, atb atbVar) {
        super(context, atbVar);
        this.q0 = foaVar;
    }

    @Override
    public final int e(int i) {
        return this.q0.c1(i);
    }
}
