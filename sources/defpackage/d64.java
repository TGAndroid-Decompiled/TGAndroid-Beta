package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class d64 extends wjc {
    public final byte o3;

    public d64(Context context, int i, int i2, boolean z, qmc qmcVar, vmc vmcVar, wmc wmcVar, yxb yxbVar, int i3, int i4) {
        super(context, i, i2, z, qmcVar, vmcVar, wmcVar, yxbVar, i3, i4);
        this.o3 = (byte) 4;
    }

    @Override
    public final boolean B1(View view) {
        switch (this.o3) {
            case 4:
                if (view instanceof rcc) {
                    rcc rccVar = (rcc) view;
                    if (rccVar.K > 0.0f || rccVar.N.d()) {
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
                gic G = this.h3.G(i);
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

    public d64(Context context, int i, int i2, boolean z, qmc qmcVar, vmc vmcVar, wmc wmcVar, yxb yxbVar, byte b) {
        super(context, i, i2, z, qmcVar, vmcVar, wmcVar, yxbVar);
        this.o3 = b;
    }

    public d64(e eVar, qmc qmcVar, vmc vmcVar, wmc wmcVar) {
        super(eVar, qmcVar, vmcVar, wmcVar);
        this.o3 = (byte) 0;
    }
}
