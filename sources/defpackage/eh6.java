package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;
public final class eh6 extends oqa {
    public final lh6 C2;

    public eh6(lh6 lh6Var, Context context, gqa gqaVar, lh6 lh6Var2, dh6 dh6Var, nvb nvbVar) {
        super(context, 0L, gqaVar, 0, null, null, null, 8, 0, lh6Var2, dh6Var, 0, nvbVar, null);
        this.C2 = lh6Var;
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
