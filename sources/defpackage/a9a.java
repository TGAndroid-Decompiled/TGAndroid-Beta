package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class a9a extends FrameLayout implements oo7 {
    public final e59 a;
    public final c9a b;

    public a9a(c9a c9aVar, Context context) {
        super(context);
        this.b = c9aVar;
        this.a = new e59((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        c9a c9aVar = this.b;
        ohb ohbVar = c9aVar.r;
        if (c9aVar.y <= 0 && i4 != 0 && i2 == 0) {
            float f = ohbVar.f0;
            float f2 = i4 + f;
            if (f2 <= f) {
                f = f2;
            }
            c9aVar.setOffset(f);
            ohbVar.f0 = f;
            ya8 currentPeerView = ohbVar.o0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            dhb dhbVar = ohbVar.w;
            if (dhbVar != null) {
                dhbVar.invalidate();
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
        c9a c9aVar = this.b;
        ohb ohbVar = c9aVar.r;
        if (c9aVar.y <= 0) {
            float f = ohbVar.f0;
            float f2 = c9aVar.c;
            if (f < f2 && i2 > 0) {
                float f3 = f + i2;
                iArr[1] = i2;
                if (f3 <= f2) {
                    f2 = f3;
                }
                c9aVar.setOffset(f2);
                ohbVar.f0 = f2;
                ya8 currentPeerView = ohbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                dhb dhbVar = ohbVar.w;
                if (dhbVar != null) {
                    dhbVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
