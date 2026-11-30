package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class m34 extends hcc {
    public final byte n3;

    public m34(Context context, int i, int i2, boolean z, zec zecVar, efc efcVar, ffc ffcVar, kqb kqbVar, int i3, int i4) {
        super(context, i, i2, z, zecVar, efcVar, ffcVar, kqbVar, i3, i4);
        this.n3 = (byte) 9;
    }

    @Override
    public final Integer Z0(int i) {
        switch (this.n3) {
            case 0:
                tac G = this.g3.G(i);
                if (G != null && G.d == 2) {
                    return 0;
                }
                return super.Z0(i);
            case 1:
            default:
                return super.Z0(i);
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

    @Override
    public final boolean x1(View view) {
        switch (this.n3) {
            case 9:
                if (view instanceof c5c) {
                    c5c c5cVar = (c5c) view;
                    if (c5cVar.G > 0.0f || c5cVar.J.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.x1(view);
        }
    }

    public m34(Context context, int i, int i2, boolean z, zec zecVar, efc efcVar, ffc ffcVar, kqb kqbVar, byte b) {
        super(context, i, i2, z, zecVar, efcVar, ffcVar, kqbVar);
        this.n3 = b;
    }

    public m34(e eVar, zec zecVar, efc efcVar, ffc ffcVar, byte b) {
        super(eVar, zecVar, efcVar, ffcVar);
        this.n3 = b;
    }
}
