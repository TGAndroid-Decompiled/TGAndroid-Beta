package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class l54 extends mhc {
    public final byte o3;

    public l54(Context context, int i, int i2, boolean z, fkc fkcVar, kkc kkcVar, lkc lkcVar, nvb nvbVar, int i3, int i4) {
        super(context, i, i2, z, fkcVar, kkcVar, lkcVar, nvbVar, i3, i4);
        this.o3 = (byte) 9;
    }

    @Override
    public final boolean B1(View view) {
        switch (this.o3) {
            case 9:
                if (view instanceof dac) {
                    dac dacVar = (dac) view;
                    if (dacVar.K > 0.0f || dacVar.N.d()) {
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
                yfc G = this.h3.G(i);
                if (G != null && G.d == 2) {
                    return 0;
                }
                return super.b1(i);
            case 1:
            default:
                return super.b1(i);
            case 2:
                return 0;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.o3) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (ul.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 2:
            default:
                super.onMeasure(i, i2);
                return;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (ul.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 4:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (ul.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 5:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (ul.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (ul.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 7:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (ul.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (ul.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
        }
    }

    public l54(Context context, int i, int i2, boolean z, fkc fkcVar, kkc kkcVar, lkc lkcVar, nvb nvbVar, byte b) {
        super(context, i, i2, z, fkcVar, kkcVar, lkcVar, nvbVar);
        this.o3 = b;
    }

    public l54(e eVar, fkc fkcVar, kkc kkcVar, lkc lkcVar, byte b) {
        super(eVar, fkcVar, kkcVar, lkcVar);
        this.o3 = b;
    }
}
