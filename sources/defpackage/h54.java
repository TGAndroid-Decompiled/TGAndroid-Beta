package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class h54 extends fhc {
    public final byte n3;

    public h54(Context context, int i, int i2, boolean z, yjc yjcVar, dkc dkcVar, ekc ekcVar, hvb hvbVar, int i3, int i4) {
        super(context, i, i2, z, yjcVar, dkcVar, ekcVar, hvbVar, i3, i4);
        this.n3 = (byte) 9;
    }

    @Override
    public final boolean A1(View view) {
        switch (this.n3) {
            case 9:
                if (view instanceof x9c) {
                    x9c x9cVar = (x9c) view;
                    if (x9cVar.K > 0.0f || x9cVar.N.d()) {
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
                rfc G = this.g3.G(i);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (pl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 2:
            default:
                super.onMeasure(i, i2);
                return;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (pl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 4:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (pl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 5:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (pl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (pl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 7:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (pl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (pl.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
        }
    }

    public h54(Context context, int i, int i2, boolean z, yjc yjcVar, dkc dkcVar, ekc ekcVar, hvb hvbVar, byte b) {
        super(context, i, i2, z, yjcVar, dkcVar, ekcVar, hvbVar);
        this.n3 = b;
    }

    public h54(e eVar, yjc yjcVar, dkc dkcVar, ekc ekcVar, byte b) {
        super(eVar, yjcVar, dkcVar, ekcVar);
        this.n3 = b;
    }
}
