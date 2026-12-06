package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class j6b extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        k6b k6bVar = (k6b) view;
        ImageView imageView = k6bVar.b;
        ao aoVar = k6bVar.a;
        int i4 = k6bVar.c;
        int i5 = yfcVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        k6bVar.c = i5;
        aoVar.c(yfcVar.m, z2, true);
        if (yfcVar.r) {
            i = svb.o6;
        } else {
            i = svb.G6;
        }
        svb.v0(i);
        if (yfcVar.r) {
            i2 = svb.o6;
        } else {
            i2 = svb.G6;
        }
        qwb.U(aoVar, i2, null);
        if (yfcVar.r) {
            i3 = svb.o6;
        } else {
            i3 = svb.G6;
        }
        qwb.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (yfcVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(n63.h);
        } else {
            if (yfcVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        k6bVar.d = z;
        k6bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new k6b(context);
    }
}
