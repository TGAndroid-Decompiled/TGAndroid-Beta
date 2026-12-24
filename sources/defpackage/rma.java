package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class rma extends FrameLayout implements gz7 {
    public final gi9 a;
    public final tma b;

    public rma(tma tmaVar, Context context) {
        super(context);
        this.b = tmaVar;
        this.a = new gi9((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        tma tmaVar = this.b;
        lwb lwbVar = tmaVar.r;
        if (tmaVar.y <= 0 && i4 != 0 && i2 == 0) {
            float f = lwbVar.i0;
            float f2 = i4 + f;
            if (f2 <= f) {
                f = f2;
            }
            tmaVar.setOffset(f);
            lwbVar.i0 = f;
            jn8 currentPeerView = lwbVar.r0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            awb awbVar = lwbVar.w;
            if (awbVar != null) {
                awbVar.invalidate();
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
        tma tmaVar = this.b;
        lwb lwbVar = tmaVar.r;
        if (tmaVar.y <= 0) {
            float f = lwbVar.i0;
            float f2 = tmaVar.c;
            if (f < f2 && i2 > 0) {
                float f3 = f + i2;
                iArr[1] = i2;
                if (f3 <= f2) {
                    f2 = f3;
                }
                tmaVar.setOffset(f2);
                lwbVar.i0 = f2;
                jn8 currentPeerView = lwbVar.r0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                awb awbVar = lwbVar.w;
                if (awbVar != null) {
                    awbVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
