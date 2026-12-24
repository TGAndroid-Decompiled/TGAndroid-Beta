package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class c64 extends pmc {
    public final byte n3;

    public c64(Context context, int i, int i2, boolean z, vpc vpcVar, aqc aqcVar, bqc bqcVar, k0c k0cVar, int i3, int i4) {
        super(context, i, i2, z, vpcVar, aqcVar, bqcVar, k0cVar, i3, i4);
        this.n3 = (byte) 4;
    }

    @Override
    public final boolean C1(View view) {
        switch (this.n3) {
            case 4:
                if (view instanceof jfc) {
                    jfc jfcVar = (jfc) view;
                    if (jfcVar.K > 0.0f || jfcVar.N.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.C1(view);
        }
    }

    @Override
    public final Integer d1(int i) {
        switch (this.n3) {
            case 0:
                ykc G = this.g3.G(i);
                if (G != null && G.d == 2) {
                    return 0;
                }
                return super.d1(i);
            default:
                return super.d1(i);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.n3) {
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

    public c64(Context context, int i, int i2, boolean z, vpc vpcVar, aqc aqcVar, bqc bqcVar, k0c k0cVar, byte b) {
        super(context, i, i2, z, vpcVar, aqcVar, bqcVar, k0cVar);
        this.n3 = b;
    }

    public c64(e eVar, vpc vpcVar, aqc aqcVar, bqc bqcVar) {
        super(eVar, vpcVar, aqcVar, bqcVar);
        this.n3 = (byte) 0;
    }
}
