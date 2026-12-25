package defpackage;

import android.content.Context;
public final class njb extends un9 {
    public int i3;
    public final mkb j3;

    public njb(mkb mkbVar, Context context) {
        super(context, null);
        this.j3 = mkbVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        sjb sjbVar;
        super.onMeasure(i, i2);
        if (this.i3 != getMeasuredHeight() && (sjbVar = this.j3.a0) != null) {
            sjbVar.f();
        }
        this.i3 = getMeasuredHeight();
    }
}
