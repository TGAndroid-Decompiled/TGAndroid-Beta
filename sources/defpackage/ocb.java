package defpackage;

import android.content.Context;
import android.view.View;
public final class ocb extends xab {
    public final pcb S;

    public ocb(pcb pcbVar, Context context, wie wieVar) {
        super(wieVar, context, false);
        this.S = pcbVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        tcb tcbVar = this.S.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(tcbVar.H1, 1073741824), View.MeasureSpec.makeMeasureSpec(tcbVar.H1, 1073741824));
    }
}
