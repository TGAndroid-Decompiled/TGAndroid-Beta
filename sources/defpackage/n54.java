package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class n54 extends whc {
    public final byte o3;

    public n54(Context context, int i, int i2, boolean z, qkc qkcVar, vkc vkcVar, wkc wkcVar, ewb ewbVar, int i3, int i4) {
        super(context, i, i2, z, qkcVar, vkcVar, wkcVar, ewbVar, i3, i4);
        this.o3 = (byte) 4;
    }

    @Override
    public final boolean B1(View view) {
        switch (this.o3) {
            case 4:
                if (view instanceof rac) {
                    rac racVar = (rac) view;
                    if (racVar.K > 0.0f || racVar.N.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.B1(view);
        }
    }

    @Override
    public final Integer b1(int i) {
        switch (this.o3) {
            case 0:
                ggc G = this.h3.G(i);
                if (G != null && G.d == 2) {
                    return 0;
                }
                return super.b1(i);
            default:
                return super.b1(i);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.o3) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (am.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (am.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (am.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public n54(Context context, int i, int i2, boolean z, qkc qkcVar, vkc vkcVar, wkc wkcVar, ewb ewbVar, byte b) {
        super(context, i, i2, z, qkcVar, vkcVar, wkcVar, ewbVar);
        this.o3 = b;
    }

    public n54(e eVar, qkc qkcVar, vkc vkcVar, wkc wkcVar) {
        super(eVar, qkcVar, vkcVar, wkcVar);
        this.o3 = (byte) 0;
    }
}
