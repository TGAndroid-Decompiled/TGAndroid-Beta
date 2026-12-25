package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class ca4 extends ptc {
    public final byte q3;

    public ca4(Context context, int i, int i2, boolean z, vwc vwcVar, axc axcVar, bxc bxcVar, z6c z6cVar, int i3, int i4) {
        super(context, i, i2, z, vwcVar, axcVar, bxcVar, z6cVar, i3, i4);
        this.q3 = (byte) 4;
    }

    @Override
    public final boolean C1(View view) {
        switch (this.q3) {
            case 4:
                if (view instanceof amc) {
                    amc amcVar = (amc) view;
                    if (amcVar.N > 0.0f || amcVar.Q.d()) {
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
        switch (this.q3) {
            case 0:
                yrc G = this.j3.G(i);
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
        switch (this.q3) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (cn.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (cn.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (cn.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public ca4(Context context, int i, int i2, boolean z, vwc vwcVar, axc axcVar, bxc bxcVar, z6c z6cVar, byte b) {
        super(context, i, i2, z, vwcVar, axcVar, bxcVar, z6cVar);
        this.q3 = b;
    }

    public ca4(e eVar, vwc vwcVar, axc axcVar, bxc bxcVar) {
        super(eVar, vwcVar, axcVar, bxcVar);
        this.q3 = (byte) 0;
    }
}
