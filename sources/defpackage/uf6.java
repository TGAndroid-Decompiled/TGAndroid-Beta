package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;
public final class uf6 extends eoa {
    public final bg6 x2;

    public uf6(bg6 bg6Var, Context context, wna wnaVar, bg6 bg6Var2, tf6 tf6Var, ysb ysbVar) {
        super(context, 0L, wnaVar, 0, null, null, null, 8, 0, bg6Var2, tf6Var, 0, ysbVar, null);
        this.x2 = bg6Var;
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
