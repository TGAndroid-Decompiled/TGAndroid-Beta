package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;
public final class ng6 extends toa {
    public final ug6 x2;

    public ng6(ug6 ug6Var, Context context, loa loaVar, ug6 ug6Var2, mg6 mg6Var, rtb rtbVar) {
        super(context, 0L, loaVar, 0, null, null, null, 8, 0, ug6Var2, mg6Var, 0, rtbVar, null);
        this.x2 = ug6Var;
    }

    @Override
    public final boolean H() {
        return true;
    }

    @Override
    public final int I0() {
        return 32;
    }

    @Override
    public final int Z0() {
        return 3;
    }

    @Override
    public final TL_stories.MediaArea getStoriesArea() {
        return this.x2.T0;
    }
}
