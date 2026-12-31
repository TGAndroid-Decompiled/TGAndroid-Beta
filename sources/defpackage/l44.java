package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class l44 extends pgf {
    public final byte q3;

    public l44(Context context, int i, int i2, boolean z, rjf rjfVar, wjf wjfVar, xjf xjfVar, wue wueVar, int i3, int i4) {
        super(context, i, i2, z, rjfVar, wjfVar, xjfVar, wueVar, i3, i4);
        this.q3 = (byte) 5;
    }

    @Override
    public final boolean C1(View view) {
        switch (this.q3) {
            case 5:
                if (view instanceof b9f) {
                    b9f b9fVar = (b9f) view;
                    if (b9fVar.N > 0.0f || b9fVar.Q.d()) {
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
                aff G = this.j3.G(i);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (pm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (pm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 4:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (pm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public l44(Context context, int i, int i2, boolean z, rjf rjfVar, wjf wjfVar, xjf xjfVar, wue wueVar, byte b) {
        super(context, i, i2, z, rjfVar, wjfVar, xjfVar, wueVar);
        this.q3 = b;
    }

    public l44(e eVar, rjf rjfVar, wjf wjfVar, xjf xjfVar) {
        super(eVar, rjfVar, wjfVar, xjfVar);
        this.q3 = (byte) 0;
    }
}
