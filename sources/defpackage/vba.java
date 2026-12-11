package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class vba extends FrameLayout implements qq7 {
    public final k89 a;
    public final xba b;

    public vba(xba xbaVar, Context context) {
        super(context);
        this.b = xbaVar;
        this.a = new k89((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        xba xbaVar = this.b;
        ukb ukbVar = xbaVar.r;
        if (xbaVar.y <= 0 && i4 != 0 && i2 == 0) {
            float f = ukbVar.f0;
            float f2 = i4 + f;
            if (f2 <= f) {
                f = f2;
            }
            xbaVar.setOffset(f);
            ukbVar.f0 = f;
            zd8 currentPeerView = ukbVar.o0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            jkb jkbVar = ukbVar.w;
            if (jkbVar != null) {
                jkbVar.invalidate();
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
        xba xbaVar = this.b;
        ukb ukbVar = xbaVar.r;
        if (xbaVar.y <= 0) {
            float f = ukbVar.f0;
            float f2 = xbaVar.c;
            if (f < f2 && i2 > 0) {
                float f3 = f + i2;
                iArr[1] = i2;
                if (f3 <= f2) {
                    f2 = f3;
                }
                xbaVar.setOffset(f2);
                ukbVar.f0 = f2;
                zd8 currentPeerView = ukbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                jkb jkbVar = ukbVar.w;
                if (jkbVar != null) {
                    jkbVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
