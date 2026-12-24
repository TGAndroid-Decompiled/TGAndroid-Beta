package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class ea4 extends yuc {
    public final byte q3;

    public ea4(Context context, int i, int i2, boolean z, dyc dycVar, iyc iycVar, jyc jycVar, h8c h8cVar, int i3, int i4) {
        super(context, i, i2, z, dycVar, iycVar, jycVar, h8cVar, i3, i4);
        this.q3 = (byte) 4;
    }

    @Override
    public final boolean C1(View view) {
        switch (this.q3) {
            case 4:
                if (view instanceof inc) {
                    inc incVar = (inc) view;
                    if (incVar.N > 0.0f || incVar.Q.d()) {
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
                htc G = this.j3.G(i);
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

    public ea4(Context context, int i, int i2, boolean z, dyc dycVar, iyc iycVar, jyc jycVar, h8c h8cVar, byte b) {
        super(context, i, i2, z, dycVar, iycVar, jycVar, h8cVar);
        this.q3 = b;
    }

    public ea4(e eVar, dyc dycVar, iyc iycVar, jyc jycVar) {
        super(eVar, dycVar, iycVar, jycVar);
        this.q3 = (byte) 0;
    }
}
