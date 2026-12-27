package defpackage;

import android.content.Context;
public final class fkb extends oo9 {
    public int i3;
    public final elb j3;

    public fkb(elb elbVar, Context context) {
        super(context, null);
        this.j3 = elbVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        kkb kkbVar;
        super.onMeasure(i, i2);
        if (this.i3 != getMeasuredHeight() && (kkbVar = this.j3.a0) != null) {
            kkbVar.f();
        }
        this.i3 = getMeasuredHeight();
    }
}
