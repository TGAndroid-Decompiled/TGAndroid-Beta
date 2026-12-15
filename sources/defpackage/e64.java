package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class e64 extends akc {
    public final byte o3;

    public e64(Context context, int i, int i2, boolean z, vmc vmcVar, anc ancVar, bnc bncVar, cyb cybVar, int i3, int i4) {
        super(context, i, i2, z, vmcVar, ancVar, bncVar, cybVar, i3, i4);
        this.o3 = (byte) 4;
    }

    @Override
    public final boolean B1(View view) {
        switch (this.o3) {
            case 4:
                if (view instanceof vcc) {
                    vcc vccVar = (vcc) view;
                    if (vccVar.K > 0.0f || vccVar.N.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.B1(view);
        }
    }

    @Override
    public final Integer c1(int i) {
        switch (this.o3) {
            case 0:
                kic G = this.h3.G(i);
                if (G != null && G.d == 2) {
                    return 0;
                }
                return super.c1(i);
            default:
                return super.c1(i);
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

    public e64(Context context, int i, int i2, boolean z, vmc vmcVar, anc ancVar, bnc bncVar, cyb cybVar, byte b) {
        super(context, i, i2, z, vmcVar, ancVar, bncVar, cybVar);
        this.o3 = b;
    }

    public e64(e eVar, vmc vmcVar, anc ancVar, bnc bncVar) {
        super(eVar, vmcVar, ancVar, bncVar);
        this.o3 = (byte) 0;
    }
}
