package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class o9a extends FrameLayout implements dp7 {
    public final v59 a;
    public final q9a b;

    public o9a(q9a q9aVar, Context context) {
        super(context);
        this.b = q9aVar;
        this.a = new v59((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        q9a q9aVar = this.b;
        gib gibVar = q9aVar.r;
        if (q9aVar.y <= 0 && i4 != 0 && i2 == 0) {
            float f = gibVar.f0;
            float f2 = i4 + f;
            if (f2 <= f) {
                f = f2;
            }
            q9aVar.setOffset(f);
            gibVar.f0 = f;
            nb8 currentPeerView = gibVar.o0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            vhb vhbVar = gibVar.w;
            if (vhbVar != null) {
                vhbVar.invalidate();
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
        q9a q9aVar = this.b;
        gib gibVar = q9aVar.r;
        if (q9aVar.y <= 0) {
            float f = gibVar.f0;
            float f2 = q9aVar.c;
            if (f < f2 && i2 > 0) {
                float f3 = f + i2;
                iArr[1] = i2;
                if (f3 <= f2) {
                    f2 = f3;
                }
                q9aVar.setOffset(f2);
                gibVar.f0 = f2;
                nb8 currentPeerView = gibVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                vhb vhbVar = gibVar.w;
                if (vhbVar != null) {
                    vhbVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
