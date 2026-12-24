package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;
public final class vj6 extends kua {
    public final ck6 k2;

    public vj6(ck6 ck6Var, Context context, cua cuaVar, ck6 ck6Var2, uj6 uj6Var, k0c k0cVar) {
        super(context, 0L, cuaVar, 0, null, null, null, 8, 0, ck6Var2, uj6Var, 0, k0cVar, null);
        this.k2 = ck6Var;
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
        return this.k2.T0;
    }
}
