package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class p54 extends gic {
    public final byte o3;

    public p54(Context context, int i, int i2, boolean z, zkc zkcVar, elc elcVar, flc flcVar, iwb iwbVar, int i3, int i4) {
        super(context, i, i2, z, zkcVar, elcVar, flcVar, iwbVar, i3, i4);
        this.o3 = (byte) 4;
    }

    @Override
    public final boolean B1(View view) {
        switch (this.o3) {
            case 4:
                if (view instanceof xac) {
                    xac xacVar = (xac) view;
                    if (xacVar.K > 0.0f || xacVar.N.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.B1(view);
        }
    }

    @Override
    public final Integer b1(int i) {
        switch (this.o3) {
            case 0:
                sgc G = this.h3.G(i);
                if (G != null && G.d == 2) {
                    return 0;
                }
                return super.b1(i);
            default:
                return super.b1(i);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.o3) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (bm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (bm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (bm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public p54(Context context, int i, int i2, boolean z, zkc zkcVar, elc elcVar, flc flcVar, iwb iwbVar, byte b) {
        super(context, i, i2, z, zkcVar, elcVar, flcVar, iwbVar);
        this.o3 = b;
    }

    public p54(e eVar, zkc zkcVar, elc elcVar, flc flcVar) {
        super(eVar, zkcVar, elcVar, flcVar);
        this.o3 = (byte) 0;
    }
}
