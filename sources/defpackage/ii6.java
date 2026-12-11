package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;
public final class ii6 extends era {
    public final pi6 C2;

    public ii6(pi6 pi6Var, Context context, wqa wqaVar, pi6 pi6Var2, hi6 hi6Var, ewb ewbVar) {
        super(context, 0L, wqaVar, 0, null, null, null, 8, 0, pi6Var2, hi6Var, 0, ewbVar, null);
        this.C2 = pi6Var;
    }

    @Override
    public final boolean I() {
        return true;
    }

    @Override
    public final int M0() {
        return 32;
    }

    @Override
    public final int d1() {
        return 3;
    }

    @Override
    public final TL_stories.MediaArea getStoriesArea() {
        return this.C2.T0;
    }
}
