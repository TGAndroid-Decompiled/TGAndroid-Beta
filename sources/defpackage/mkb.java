package defpackage;

import android.content.Context;
public final class mkb extends uo9 {
    public int i3;
    public final llb j3;

    public mkb(llb llbVar, Context context) {
        super(context, null);
        this.j3 = llbVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        rkb rkbVar;
        super.onMeasure(i, i2);
        if (this.i3 != getMeasuredHeight() && (rkbVar = this.j3.a0) != null) {
            rkbVar.f();
        }
        this.i3 = getMeasuredHeight();
    }
}
