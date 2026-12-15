package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;
public final class hj6 extends rsa {
    public final oj6 C2;

    public hj6(oj6 oj6Var, Context context, jsa jsaVar, oj6 oj6Var2, gj6 gj6Var, ayb aybVar) {
        super(context, 0L, jsaVar, 0, null, null, null, 8, 0, oj6Var2, gj6Var, 0, aybVar, null);
        this.C2 = oj6Var;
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
