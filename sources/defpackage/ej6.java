package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;
public final class ej6 extends nsa {
    public final lj6 C2;

    public ej6(lj6 lj6Var, Context context, fsa fsaVar, lj6 lj6Var2, dj6 dj6Var, rxb rxbVar) {
        super(context, 0L, fsaVar, 0, null, null, null, 8, 0, lj6Var2, dj6Var, 0, rxbVar, null);
        this.C2 = lj6Var;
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
