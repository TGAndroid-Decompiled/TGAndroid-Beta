package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;
public final class jj6 extends tsa {
    public final qj6 C2;

    public jj6(qj6 qj6Var, Context context, lsa lsaVar, qj6 qj6Var2, ij6 ij6Var, cyb cybVar) {
        super(context, 0L, lsaVar, 0, null, null, null, 8, 0, qj6Var2, ij6Var, 0, cybVar, null);
        this.C2 = qj6Var;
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
