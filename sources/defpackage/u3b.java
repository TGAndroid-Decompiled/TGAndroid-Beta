package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class u3b extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        v3b v3bVar = (v3b) view;
        ImageView imageView = v3bVar.b;
        hn hnVar = v3bVar.a;
        int i4 = v3bVar.c;
        int i5 = fdcVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        v3bVar.c = i5;
        hnVar.c(fdcVar.m, z2, true);
        if (fdcVar.r) {
            i = ctb.o6;
        } else {
            i = ctb.G6;
        }
        ctb.u0(i);
        if (fdcVar.r) {
            i2 = ctb.o6;
        } else {
            i2 = ctb.G6;
        }
        aub.U(hnVar, i2, null);
        if (fdcVar.r) {
            i3 = ctb.o6;
        } else {
            i3 = ctb.G6;
        }
        aub.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (fdcVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(q53.h);
        } else {
            if (fdcVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        v3bVar.d = z;
        v3bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new v3b(context);
    }
}
