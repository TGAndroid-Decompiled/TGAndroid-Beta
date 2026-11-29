package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class i44 extends scc {
    public final byte n3;

    public i44(Context context, int i, int i2, boolean z, kfc kfcVar, pfc pfcVar, qfc qfcVar, wqb wqbVar, int i3, int i4) {
        super(context, i, i2, z, kfcVar, pfcVar, qfcVar, wqbVar, i3, i4);
        this.n3 = (byte) 9;
    }

    @Override
    public final Integer Y0(int i) {
        switch (this.n3) {
            case 0:
                ebc G = this.g3.G(i);
                if (G != null && G.d == 2) {
                    return 0;
                }
                return super.Y0(i);
            case 1:
            default:
                return super.Y0(i);
            case 2:
                return 0;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.n3) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (hm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 2:
            default:
                super.onMeasure(i, i2);
                return;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (hm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 4:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (hm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 5:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (hm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (hm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 7:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (hm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (hm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
        }
    }

    @Override
    public final boolean w1(View view) {
        switch (this.n3) {
            case 9:
                if (view instanceof m5c) {
                    m5c m5cVar = (m5c) view;
                    if (m5cVar.G > 0.0f || m5cVar.J.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.w1(view);
        }
    }

    public i44(Context context, int i, int i2, boolean z, kfc kfcVar, pfc pfcVar, qfc qfcVar, wqb wqbVar, byte b) {
        super(context, i, i2, z, kfcVar, pfcVar, qfcVar, wqbVar);
        this.n3 = b;
    }

    public i44(e eVar, kfc kfcVar, pfc pfcVar, qfc qfcVar, byte b) {
        super(eVar, kfcVar, pfcVar, qfcVar);
        this.n3 = b;
    }
}
