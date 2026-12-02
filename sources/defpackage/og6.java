package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;
public final class og6 extends uoa {
    public final vg6 x2;

    public og6(vg6 vg6Var, Context context, moa moaVar, vg6 vg6Var2, ng6 ng6Var, stb stbVar) {
        super(context, 0L, moaVar, 0, null, null, null, 8, 0, vg6Var2, ng6Var, 0, stbVar, null);
        this.x2 = vg6Var;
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
