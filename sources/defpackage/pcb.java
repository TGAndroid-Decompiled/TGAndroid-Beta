package defpackage;

import android.content.Context;
public final class pcb extends bi9 {
    public int f3;
    public final pdb g3;

    public pcb(pdb pdbVar, Context context) {
        super(context, null);
        this.g3 = pdbVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ucb ucbVar;
        super.onMeasure(i, i2);
        if (this.f3 != getMeasuredHeight() && (ucbVar = this.g3.X) != null) {
            ucbVar.f();
        }
        this.f3 = getMeasuredHeight();
    }
}
