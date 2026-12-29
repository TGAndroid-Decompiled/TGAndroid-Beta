package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class bea extends FrameLayout implements ct7 {
    public final ua9 a;
    public final dea b;

    public bea(dea deaVar, Context context) {
        super(context);
        this.b = deaVar;
        this.a = new ua9((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        dea deaVar = this.b;
        lmb lmbVar = deaVar.r;
        if (deaVar.y <= 0 && i4 != 0 && i2 == 0) {
            float f = lmbVar.i0;
            float f2 = i4 + f;
            if (f2 <= f) {
                f = f2;
            }
            deaVar.setOffset(f);
            lmbVar.i0 = f;
            tg8 currentPeerView = lmbVar.r0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            amb ambVar = lmbVar.w;
            if (ambVar != null) {
                ambVar.invalidate();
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
        dea deaVar = this.b;
        lmb lmbVar = deaVar.r;
        if (deaVar.y <= 0) {
            float f = lmbVar.i0;
            float f2 = deaVar.c;
            if (f < f2 && i2 > 0) {
                float f3 = f + i2;
                iArr[1] = i2;
                if (f3 <= f2) {
                    f2 = f3;
                }
                deaVar.setOffset(f2);
                lmbVar.i0 = f2;
                tg8 currentPeerView = lmbVar.r0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                amb ambVar = lmbVar.w;
                if (ambVar != null) {
                    ambVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
