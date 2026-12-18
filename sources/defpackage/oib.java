package defpackage;

import android.content.Context;
public final class oib extends bn9 {
    public int j3;
    public final njb k3;

    public oib(njb njbVar, Context context) {
        super(context, null);
        this.k3 = njbVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        tib tibVar;
        super.onMeasure(i, i2);
        if (this.j3 != getMeasuredHeight() && (tibVar = this.k3.a0) != null) {
            tibVar.f();
        }
        this.j3 = getMeasuredHeight();
    }
}
