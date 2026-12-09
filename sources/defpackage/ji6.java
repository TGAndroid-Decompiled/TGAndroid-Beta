package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;
public final class ji6 extends kra {
    public final qi6 C2;

    public ji6(qi6 qi6Var, Context context, cra craVar, qi6 qi6Var2, ii6 ii6Var, iwb iwbVar) {
        super(context, 0L, craVar, 0, null, null, null, 8, 0, qi6Var2, ii6Var, 0, iwbVar, null);
        this.C2 = qi6Var;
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
