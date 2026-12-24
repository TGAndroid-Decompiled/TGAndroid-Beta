package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class hsa extends ScrollSlidingTextTabStrip {
    public final kua r0;

    public hsa(kua kuaVar, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.r0 = kuaVar;
    }

    @Override
    public final int f(int i) {
        return this.r0.i1(i);
    }
}
