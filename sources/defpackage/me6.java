package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;
public final class me6 extends zla {
    public final te6 x2;

    public me6(te6 te6Var, Context context, rla rlaVar, te6 te6Var2, le6 le6Var, wqb wqbVar) {
        super(context, 0L, rlaVar, 0, null, null, null, 8, 0, te6Var2, le6Var, 0, wqbVar, null);
        this.x2 = te6Var;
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
