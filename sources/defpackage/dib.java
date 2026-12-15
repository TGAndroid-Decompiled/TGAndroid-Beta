package defpackage;

import android.content.Context;
public final class dib extends vc6 {
    public final fib u0;

    public dib(fib fibVar, Context context, float f) {
        super(context, f);
        this.u0 = fibVar;
    }

    @Override
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
