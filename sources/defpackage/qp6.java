package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;
public final class qp6 extends s1b {
    public final xp6 n2;

    public qp6(xp6 xp6Var, Context context, k1b k1bVar, xp6 xp6Var2, pp6 pp6Var, krd krdVar) {
        super(context, 0L, k1bVar, 0, null, null, null, 8, 0, xp6Var2, pp6Var, 0, krdVar, null);
        this.n2 = xp6Var;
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
