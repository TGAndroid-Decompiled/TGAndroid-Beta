package defpackage;

import android.content.Context;
public final class v9a extends eaa {
    public final w9a L;

    public v9a(w9a w9aVar, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.L = w9aVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        w9a w9aVar = this.L;
        w9aVar.g2 = ul.M(78.0f) + measuredHeight;
        w9aVar.f2.G();
    }
}
