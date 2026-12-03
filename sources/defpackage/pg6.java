package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stories;
public final class pg6 extends uoa {
    public final wg6 z2;

    public pg6(wg6 wg6Var, Context context, moa moaVar, wg6 wg6Var2, og6 og6Var, stb stbVar) {
        super(context, 0L, moaVar, 0, null, null, null, 8, 0, wg6Var2, og6Var, 0, stbVar, null);
        this.z2 = wg6Var;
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
        return this.z2.T0;
    }
}
