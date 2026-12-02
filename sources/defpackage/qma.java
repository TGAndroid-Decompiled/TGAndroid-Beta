package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class qma extends ScrollSlidingTextTabStrip {
    public final uoa q0;

    public qma(uoa uoaVar, Context context, stb stbVar) {
        super(context, stbVar);
        this.q0 = uoaVar;
    }

    @Override
    public final int e(int i) {
        return this.q0.c1(i);
    }
}
