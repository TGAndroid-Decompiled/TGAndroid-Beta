package defpackage;

import android.content.Context;
public final class k5a extends t5a {
    public final l5a L;

    public k5a(l5a l5aVar, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.L = l5aVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        l5a l5aVar = this.L;
        l5aVar.k2 = hm.L(78.0f) + measuredHeight;
        l5aVar.j2.G();
    }
}
