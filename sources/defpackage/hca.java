package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class hca extends FrameLayout implements xr7 {
    public final b99 a;
    public final jca b;

    public hca(jca jcaVar, Context context) {
        super(context);
        this.b = jcaVar;
        this.a = new b99((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        jca jcaVar = this.b;
        qkb qkbVar = jcaVar.r;
        if (jcaVar.y <= 0 && i4 != 0 && i2 == 0) {
            float f = qkbVar.i0;
            float f2 = i4 + f;
            if (f2 <= f) {
                f = f2;
            }
            jcaVar.setOffset(f);
            qkbVar.i0 = f;
            bf8 currentPeerView = qkbVar.r0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            fkb fkbVar = qkbVar.w;
            if (fkbVar != null) {
                fkbVar.invalidate();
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
        jca jcaVar = this.b;
        qkb qkbVar = jcaVar.r;
        if (jcaVar.y <= 0) {
            float f = qkbVar.i0;
            float f2 = jcaVar.c;
            if (f < f2 && i2 > 0) {
                float f3 = f + i2;
                iArr[1] = i2;
                if (f3 <= f2) {
                    f2 = f3;
                }
                jcaVar.setOffset(f2);
                qkbVar.i0 = f2;
                bf8 currentPeerView = qkbVar.r0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                fkb fkbVar = qkbVar.w;
                if (fkbVar != null) {
                    fkbVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
