package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class mqa extends ScrollSlidingTextTabStrip {
    public final rsa r0;

    public mqa(rsa rsaVar, Context context, ayb aybVar) {
        super(context, aybVar);
        this.r0 = rsaVar;
    }

    @Override
    public final int f(int i) {
        return this.r0.g1(i);
    }
}
