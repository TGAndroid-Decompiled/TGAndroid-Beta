package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class e64 extends yjc {
    public final byte o3;

    public e64(Context context, int i, int i2, boolean z, smc smcVar, xmc xmcVar, ymc ymcVar, ayb aybVar, int i3, int i4) {
        super(context, i, i2, z, smcVar, xmcVar, ymcVar, aybVar, i3, i4);
        this.o3 = (byte) 4;
    }

    @Override
    public final boolean B1(View view) {
        switch (this.o3) {
            case 4:
                if (view instanceof tcc) {
                    tcc tccVar = (tcc) view;
                    if (tccVar.K > 0.0f || tccVar.N.d()) {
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
                iic G = this.h3.G(i);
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

    public e64(Context context, int i, int i2, boolean z, smc smcVar, xmc xmcVar, ymc ymcVar, ayb aybVar, byte b) {
        super(context, i, i2, z, smcVar, xmcVar, ymcVar, aybVar);
        this.o3 = b;
    }

    public e64(e eVar, smc smcVar, xmc xmcVar, ymc ymcVar) {
        super(eVar, smcVar, xmcVar, ymcVar);
        this.o3 = (byte) 0;
    }
}
