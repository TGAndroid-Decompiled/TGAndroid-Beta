package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class g54 extends pfc {
    public final byte n3;

    public g54(Context context, int i, int i2, boolean z, iic iicVar, nic nicVar, oic oicVar, rtb rtbVar, int i3, int i4) {
        super(context, i, i2, z, iicVar, nicVar, oicVar, rtbVar, i3, i4);
        this.n3 = (byte) 9;
    }

    @Override
    public final boolean B1(View view) {
        switch (this.n3) {
            case 9:
                if (view instanceof i8c) {
                    i8c i8cVar = (i8c) view;
                    if (i8cVar.K > 0.0f || i8cVar.N.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.B1(view);
        }
    }

    @Override
    public final Integer a1(int i) {
        switch (this.n3) {
            case 0:
                bec G = this.g3.G(i);
                if (G != null && G.d == 2) {
                    return 0;
                }
                return super.a1(i);
            case 1:
            default:
                return super.a1(i);
            case 2:
                return 0;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.n3) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (ol.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 2:
            default:
                super.onMeasure(i, i2);
                return;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (ol.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 4:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (ol.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 5:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (ol.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (ol.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 7:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (ol.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (ol.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
        }
    }

    public g54(Context context, int i, int i2, boolean z, iic iicVar, nic nicVar, oic oicVar, rtb rtbVar, byte b) {
        super(context, i, i2, z, iicVar, nicVar, oicVar, rtbVar);
        this.n3 = b;
    }

    public g54(e eVar, iic iicVar, nic nicVar, oic oicVar, byte b) {
        super(eVar, iicVar, nicVar, oicVar);
        this.n3 = b;
    }
}
