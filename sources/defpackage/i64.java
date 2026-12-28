package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class i64 extends t4f {
    public final byte q3;

    public i64(Context context, int i, int i2, boolean z, w7f w7fVar, b8f b8fVar, c8f c8fVar, wie wieVar, int i3, int i4) {
        super(context, i, i2, z, w7fVar, b8fVar, c8fVar, wieVar, i3, i4);
        this.q3 = (byte) 5;
    }

    @Override
    public final boolean C1(View view) {
        switch (this.q3) {
            case 5:
                if (view instanceof oxe) {
                    oxe oxeVar = (oxe) view;
                    if (oxeVar.N > 0.0f || oxeVar.Q.d()) {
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
                d3f G = this.j3.G(i);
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

    public i64(Context context, int i, int i2, boolean z, w7f w7fVar, b8f b8fVar, c8f c8fVar, wie wieVar, byte b) {
        super(context, i, i2, z, w7fVar, b8fVar, c8fVar, wieVar);
        this.q3 = b;
    }

    public i64(e eVar, w7f w7fVar, b8f b8fVar, c8f c8fVar) {
        super(eVar, w7fVar, b8fVar, c8fVar);
        this.q3 = (byte) 0;
    }
}
