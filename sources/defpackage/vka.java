package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class vka extends ScrollSlidingTextTabStrip {
    public final yma q0;

    public vka(yma ymaVar, Context context, trb trbVar) {
        super(context, trbVar);
        this.q0 = ymaVar;
    }

    @Override
    public final int e(int i) {
        return this.q0.c1(i);
    }
}
