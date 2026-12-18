package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_fragment;
public final class uy4 implements Runnable {
    public final byte a;
    public final Context b;
    public final int c;
    public final jz0 d;
    public final String e;
    public final TL_fragment.TL_collectibleInfo f;
    public final f6c h;

    public uy4(Context context, int i, jz0 jz0Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, f6c f6cVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = jz0Var;
        this.e = str;
        this.f = tL_collectibleInfo;
        this.h = f6cVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bvc.f(this.b, this.c, this.d, this.e, this.f, this.h);
                return;
            default:
                bvc.f(this.b, this.c, this.d, this.e, this.f, this.h);
                return;
        }
    }
}
