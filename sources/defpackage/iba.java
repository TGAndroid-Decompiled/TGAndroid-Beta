package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class iba extends FrameLayout implements vp7 {
    public final n79 a;
    public final kba b;

    public iba(kba kbaVar, Context context) {
        super(context);
        this.b = kbaVar;
        this.a = new n79((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        kba kbaVar = this.b;
        dkb dkbVar = kbaVar.r;
        if (kbaVar.y <= 0 && i4 != 0 && i2 == 0) {
            float f = dkbVar.f0;
            float f2 = i4 + f;
            if (f2 <= f) {
                f = f2;
            }
            kbaVar.setOffset(f);
            dkbVar.f0 = f;
            dd8 currentPeerView = dkbVar.o0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            sjb sjbVar = dkbVar.w;
            if (sjbVar != null) {
                sjbVar.invalidate();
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
        kba kbaVar = this.b;
        dkb dkbVar = kbaVar.r;
        if (kbaVar.y <= 0) {
            float f = dkbVar.f0;
            float f2 = kbaVar.c;
            if (f < f2 && i2 > 0) {
                float f3 = f + i2;
                iArr[1] = i2;
                if (f3 <= f2) {
                    f2 = f3;
                }
                kbaVar.setOffset(f2);
                dkbVar.f0 = f2;
                dd8 currentPeerView = dkbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                sjb sjbVar = dkbVar.w;
                if (sjbVar != null) {
                    sjbVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
