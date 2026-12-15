package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;
public final class gj6 extends qsa {
    public final nj6 C2;

    public gj6(nj6 nj6Var, Context context, isa isaVar, nj6 nj6Var2, fj6 fj6Var, yxb yxbVar) {
        super(context, 0L, isaVar, 0, null, null, null, 8, 0, nj6Var2, fj6Var, 0, yxbVar, null);
        this.C2 = nj6Var;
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
