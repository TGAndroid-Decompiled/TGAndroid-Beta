package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class p6a extends FrameLayout implements mm7 {
    public final u29 a;
    public final r6a b;

    public p6a(r6a r6aVar, Context context) {
        super(context);
        this.b = r6aVar;
        this.a = new u29((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        r6a r6aVar = this.b;
        cfb cfbVar = r6aVar.r;
        if (r6aVar.y <= 0 && i4 != 0 && i2 == 0) {
            float f = cfbVar.f0;
            float f2 = i4 + f;
            if (f2 <= f) {
                f = f2;
            }
            r6aVar.setOffset(f);
            cfbVar.f0 = f;
            m88 currentPeerView = cfbVar.o0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            reb rebVar = cfbVar.w;
            if (rebVar != null) {
                rebVar.invalidate();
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
        r6a r6aVar = this.b;
        cfb cfbVar = r6aVar.r;
        if (r6aVar.y <= 0) {
            float f = cfbVar.f0;
            float f2 = r6aVar.c;
            if (f < f2 && i2 > 0) {
                float f3 = f + i2;
                iArr[1] = i2;
                if (f3 <= f2) {
                    f2 = f3;
                }
                r6aVar.setOffset(f2);
                cfbVar.f0 = f2;
                m88 currentPeerView = cfbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                reb rebVar = cfbVar.w;
                if (rebVar != null) {
                    rebVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
