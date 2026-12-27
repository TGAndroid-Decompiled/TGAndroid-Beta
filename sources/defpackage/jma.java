package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class jma extends FrameLayout implements dz7 {
    public final ai9 a;
    public final lma b;

    public jma(lma lmaVar, Context context) {
        super(context);
        this.b = lmaVar;
        this.a = new ai9((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        lma lmaVar = this.b;
        ewb ewbVar = lmaVar.r;
        if (lmaVar.y <= 0 && i4 != 0 && i2 == 0) {
            float f = ewbVar.i0;
            float f2 = i4 + f;
            if (f2 <= f) {
                f = f2;
            }
            lmaVar.setOffset(f);
            ewbVar.i0 = f;
            fn8 currentPeerView = ewbVar.r0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            tvb tvbVar = ewbVar.w;
            if (tvbVar != null) {
                tvbVar.invalidate();
            }
        }
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        if (this.b.y <= 0 && i == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        this.a.b = i;
    }

    @Override
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        lma lmaVar = this.b;
        ewb ewbVar = lmaVar.r;
        if (lmaVar.y <= 0) {
            float f = ewbVar.i0;
            float f2 = lmaVar.c;
            if (f < f2 && i2 > 0) {
                float f3 = f + i2;
                iArr[1] = i2;
                if (f3 <= f2) {
                    f2 = f3;
                }
                lmaVar.setOffset(f2);
                ewbVar.i0 = f2;
                fn8 currentPeerView = ewbVar.r0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                tvb tvbVar = ewbVar.w;
                if (tvbVar != null) {
                    tvbVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
