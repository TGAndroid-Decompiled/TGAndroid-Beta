package defpackage;

import android.content.Context;
import android.view.View;
public final class enb extends nlb {
    public final fnb S;

    public enb(fnb fnbVar, Context context, z6c z6cVar) {
        super(z6cVar, context, false);
        this.S = fnbVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        jnb jnbVar = this.S.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(jnbVar.H1, 1073741824), View.MeasureSpec.makeMeasureSpec(jnbVar.H1, 1073741824));
    }
}
