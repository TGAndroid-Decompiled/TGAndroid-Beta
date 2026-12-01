package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;
public final class tf6 extends foa {
    public final ag6 x2;

    public tf6(ag6 ag6Var, Context context, xna xnaVar, ag6 ag6Var2, sf6 sf6Var, atb atbVar) {
        super(context, 0L, xnaVar, 0, null, null, null, 8, 0, ag6Var2, sf6Var, 0, atbVar, null);
        this.x2 = ag6Var;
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
