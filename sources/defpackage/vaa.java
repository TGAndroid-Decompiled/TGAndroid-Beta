package defpackage;

import android.content.Context;
public final class vaa extends eba {
    public final waa O;

    public vaa(waa waaVar, Context context, wie wieVar) {
        super(context, wieVar);
        this.O = waaVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        waa waaVar = this.O;
        waaVar.j2 = nm.M(78.0f) + measuredHeight;
        waaVar.i2.G();
    }
}
