package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;
public final class up6 extends a1b {
    public final bq6 n2;

    public up6(bq6 bq6Var, Context context, s0b s0bVar, bq6 bq6Var2, tp6 tp6Var, z6c z6cVar) {
        super(context, 0L, s0bVar, 0, null, null, null, 8, 0, bq6Var2, tp6Var, 0, z6cVar, null);
        this.n2 = bq6Var;
    }

    @Override
    public final boolean I() {
        return true;
    }

    @Override
    public final int O0() {
        return 32;
    }

    @Override
    public final int f1() {
        return 3;
    }

    @Override
    public final TL_stories.MediaArea getStoriesArea() {
        return this.n2.W0;
    }
}
