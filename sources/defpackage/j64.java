package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class j64 extends l8f {
    public final byte q3;

    public j64(Context context, int i, int i2, boolean z, nbf nbfVar, sbf sbfVar, tbf tbfVar, ule uleVar, int i3, int i4) {
        super(context, i, i2, z, nbfVar, sbfVar, tbfVar, uleVar, i3, i4);
        this.q3 = (byte) 5;
    }

    @Override
    public final boolean C1(View view) {
        switch (this.q3) {
            case 5:
                if (view instanceof r0f) {
                    r0f r0fVar = (r0f) view;
                    if (r0fVar.N > 0.0f || r0fVar.Q.d()) {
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
                v6f G = this.j3.G(i);
                if (G != null && G.d == 2) {
                    return 0;
                }
                return super.d1(i);
            case 1:
                return 0;
            default:
                return super.d1(i);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.q3) {
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (nm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (nm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 4:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (nm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public j64(Context context, int i, int i2, boolean z, nbf nbfVar, sbf sbfVar, tbf tbfVar, ule uleVar, byte b) {
        super(context, i, i2, z, nbfVar, sbfVar, tbfVar, uleVar);
        this.q3 = b;
    }

    public j64(e eVar, nbf nbfVar, sbf sbfVar, tbf tbfVar) {
        super(eVar, nbfVar, sbfVar, tbfVar);
        this.q3 = (byte) 0;
    }
}
