package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class cda extends FrameLayout implements pr7 {
    public final o99 a;
    public final eda b;

    public cda(eda edaVar, Context context) {
        super(context);
        this.b = edaVar;
        this.a = new o99((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        eda edaVar = this.b;
        nmb nmbVar = edaVar.r;
        if (edaVar.y <= 0 && i4 != 0 && i2 == 0) {
            float f = nmbVar.f0;
            float f2 = i4 + f;
            if (f2 <= f) {
                f = f2;
            }
            edaVar.setOffset(f);
            nmbVar.f0 = f;
            ef8 currentPeerView = nmbVar.o0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            cmb cmbVar = nmbVar.w;
            if (cmbVar != null) {
                cmbVar.invalidate();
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
        eda edaVar = this.b;
        nmb nmbVar = edaVar.r;
        if (edaVar.y <= 0) {
            float f = nmbVar.f0;
            float f2 = edaVar.c;
            if (f < f2 && i2 > 0) {
                float f3 = f + i2;
                iArr[1] = i2;
                if (f3 <= f2) {
                    f2 = f3;
                }
                edaVar.setOffset(f2);
                nmbVar.f0 = f2;
                ef8 currentPeerView = nmbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                cmb cmbVar = nmbVar.w;
                if (cmbVar != null) {
                    cmbVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
