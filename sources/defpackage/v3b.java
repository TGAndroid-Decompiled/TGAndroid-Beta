package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class v3b extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        w3b w3bVar = (w3b) view;
        ImageView imageView = w3bVar.b;
        hn hnVar = w3bVar.a;
        int i4 = w3bVar.c;
        int i5 = hdcVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        w3bVar.c = i5;
        hnVar.c(hdcVar.m, z2, true);
        if (hdcVar.r) {
            i = etb.o6;
        } else {
            i = etb.G6;
        }
        etb.u0(i);
        if (hdcVar.r) {
            i2 = etb.o6;
        } else {
            i2 = etb.G6;
        }
        cub.U(hnVar, i2, null);
        if (hdcVar.r) {
            i3 = etb.o6;
        } else {
            i3 = etb.G6;
        }
        cub.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (hdcVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(q53.h);
        } else {
            if (hdcVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        w3bVar.d = z;
        w3bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new w3b(context);
    }
}
