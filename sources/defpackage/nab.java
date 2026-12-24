package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class nab extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        oab oabVar = (oab) view;
        ImageView imageView = oabVar.b;
        jo joVar = oabVar.a;
        int i4 = oabVar.c;
        int i5 = ykcVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        oabVar.c = i5;
        joVar.c(ykcVar.m, z2, true);
        if (ykcVar.r) {
            i = p0c.i6;
        } else {
            i = p0c.A6;
        }
        p0c.t0(i);
        if (ykcVar.r) {
            i2 = p0c.i6;
        } else {
            i2 = p0c.A6;
        }
        r1c.U(joVar, i2, null);
        if (ykcVar.r) {
            i3 = p0c.i6;
        } else {
            i3 = p0c.A6;
        }
        r1c.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (ykcVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(a73.h);
        } else {
            if (ykcVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        oabVar.d = z;
        oabVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new oab(context);
    }
}
