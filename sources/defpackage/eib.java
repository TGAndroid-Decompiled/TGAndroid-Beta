package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class eib extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        fib fibVar = (fib) view;
        ImageView imageView = fibVar.b;
        ip ipVar = fibVar.a;
        int i4 = fibVar.c;
        int i5 = lceVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        fibVar.c = i5;
        ipVar.c(lceVar.m, z2, true);
        if (lceVar.r) {
            i = ord.i6;
        } else {
            i = ord.A6;
        }
        ord.t0(i);
        if (lceVar.r) {
            i2 = ord.i6;
        } else {
            i2 = ord.A6;
        }
        qsd.U(ipVar, i2, null);
        if (lceVar.r) {
            i3 = ord.i6;
        } else {
            i3 = ord.A6;
        }
        qsd.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (lceVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(d93.h);
        } else {
            if (lceVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        fibVar.d = z;
        fibVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new fib(context);
    }
}
