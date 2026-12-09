package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class cca extends FrameLayout implements dr7 {
    public final t89 a;
    public final eca b;

    public cca(eca ecaVar, Context context) {
        super(context);
        this.b = ecaVar;
        this.a = new t89((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        eca ecaVar = this.b;
        zkb zkbVar = ecaVar.r;
        if (ecaVar.y <= 0 && i4 != 0 && i2 == 0) {
            float f = zkbVar.f0;
            float f2 = i4 + f;
            if (f2 <= f) {
                f = f2;
            }
            ecaVar.setOffset(f);
            zkbVar.f0 = f;
            ie8 currentPeerView = zkbVar.o0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            okb okbVar = zkbVar.w;
            if (okbVar != null) {
                okbVar.invalidate();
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
        eca ecaVar = this.b;
        zkb zkbVar = ecaVar.r;
        if (ecaVar.y <= 0) {
            float f = zkbVar.f0;
            float f2 = ecaVar.c;
            if (f < f2 && i2 > 0) {
                float f3 = f + i2;
                iArr[1] = i2;
                if (f3 <= f2) {
                    f2 = f3;
                }
                ecaVar.setOffset(f2);
                zkbVar.f0 = f2;
                ie8 currentPeerView = zkbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                okb okbVar = zkbVar.w;
                if (okbVar != null) {
                    okbVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
