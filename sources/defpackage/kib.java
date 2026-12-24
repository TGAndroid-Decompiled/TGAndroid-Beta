package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class kib extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        lib libVar = (lib) view;
        ImageView imageView = libVar.b;
        kp kpVar = libVar.a;
        int i4 = libVar.c;
        int i5 = htcVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        libVar.c = i5;
        kpVar.c(htcVar.m, z2, true);
        if (htcVar.r) {
            i = l8c.i6;
        } else {
            i = l8c.A6;
        }
        l8c.t0(i);
        if (htcVar.r) {
            i2 = l8c.i6;
        } else {
            i2 = l8c.A6;
        }
        n9c.U(kpVar, i2, null);
        if (htcVar.r) {
            i3 = l8c.i6;
        } else {
            i3 = l8c.A6;
        }
        n9c.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (htcVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(m93.h);
        } else {
            if (htcVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        libVar.d = z;
        libVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new lib(context);
    }
}
