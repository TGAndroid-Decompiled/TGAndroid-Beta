package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class g54 extends qfc {
    public final byte n3;

    public g54(Context context, int i, int i2, boolean z, jic jicVar, oic oicVar, pic picVar, stb stbVar, int i3, int i4) {
        super(context, i, i2, z, jicVar, oicVar, picVar, stbVar, i3, i4);
        this.n3 = (byte) 9;
    }

    @Override
    public final boolean B1(View view) {
        switch (this.n3) {
            case 9:
                if (view instanceof j8c) {
                    j8c j8cVar = (j8c) view;
                    if (j8cVar.K > 0.0f || j8cVar.N.d()) {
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
                cec G = this.g3.G(i);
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

    public g54(Context context, int i, int i2, boolean z, jic jicVar, oic oicVar, pic picVar, stb stbVar, byte b) {
        super(context, i, i2, z, jicVar, oicVar, picVar, stbVar);
        this.n3 = b;
    }

    public g54(e eVar, jic jicVar, oic oicVar, pic picVar, byte b) {
        super(eVar, jicVar, oicVar, picVar);
        this.n3 = b;
    }
}
