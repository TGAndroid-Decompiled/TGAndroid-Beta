package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;
public final class rd6 extends sla {
    public final yd6 x2;

    public rd6(yd6 yd6Var, Context context, kla klaVar, yd6 yd6Var2, qd6 qd6Var, kqb kqbVar) {
        super(context, 0L, klaVar, 0, null, null, null, 8, 0, yd6Var2, qd6Var, 0, kqbVar, null);
        this.x2 = yd6Var;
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
