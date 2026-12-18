package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;
public final class oo6 extends m0b {
    public final vo6 m2;

    public oo6(vo6 vo6Var, Context context, e0b e0bVar, vo6 vo6Var2, no6 no6Var, f6c f6cVar) {
        super(context, 0L, e0bVar, 0, null, null, null, 8, 0, vo6Var2, no6Var, 0, f6cVar, null);
        this.m2 = vo6Var;
    }

    @Override
    public final boolean H() {
        return true;
    }

    @Override
    public final int N0() {
        return 32;
    }

    @Override
    public final int e1() {
        return 3;
    }

    @Override
    public final TL_stories.MediaArea getStoriesArea() {
        return this.m2.W0;
    }
}
