package defpackage;

import android.content.Context;
public final class mja extends vja {
    public final nja O;

    public mja(nja njaVar, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.O = njaVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        nja njaVar = this.O;
        njaVar.j2 = cm.M(78.0f) + measuredHeight;
        njaVar.i2.G();
    }
}
