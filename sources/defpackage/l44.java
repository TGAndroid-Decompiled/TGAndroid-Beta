package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class l44 extends vec {
    public final byte n3;

    public l44(Context context, int i, int i2, boolean z, ohc ohcVar, thc thcVar, uhc uhcVar, atb atbVar, int i3, int i4) {
        super(context, i, i2, z, ohcVar, thcVar, uhcVar, atbVar, i3, i4);
        this.n3 = (byte) 9;
    }

    @Override
    public final boolean A1(View view) {
        switch (this.n3) {
            case 9:
                if (view instanceof q7c) {
                    q7c q7cVar = (q7c) view;
                    if (q7cVar.K > 0.0f || q7cVar.N.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.A1(view);
        }
    }

    @Override
    public final Integer a1(int i) {
        switch (this.n3) {
            case 0:
                hdc G = this.g3.G(i);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (gl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 2:
            default:
                super.onMeasure(i, i2);
                return;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (gl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 4:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (gl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 5:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (gl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (gl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 7:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (gl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (gl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
        }
    }

    public l44(Context context, int i, int i2, boolean z, ohc ohcVar, thc thcVar, uhc uhcVar, atb atbVar, byte b) {
        super(context, i, i2, z, ohcVar, thcVar, uhcVar, atbVar);
        this.n3 = b;
    }

    public l44(e eVar, ohc ohcVar, thc thcVar, uhc uhcVar, byte b) {
        super(eVar, ohcVar, thcVar, uhcVar);
        this.n3 = b;
    }
}
