package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class b7b extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        c7b c7bVar = (c7b) view;
        ImageView imageView = c7bVar.b;
        io ioVar = c7bVar.a;
        int i4 = c7bVar.c;
        int i5 = ggcVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        c7bVar.c = i5;
        ioVar.c(ggcVar.m, z2, true);
        if (ggcVar.r) {
            i = jwb.o6;
        } else {
            i = jwb.G6;
        }
        jwb.v0(i);
        if (ggcVar.r) {
            i2 = jwb.o6;
        } else {
            i2 = jwb.G6;
        }
        hxb.U(ioVar, i2, null);
        if (ggcVar.r) {
            i3 = jwb.o6;
        } else {
            i3 = jwb.G6;
        }
        hxb.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (ggcVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(r63.h);
        } else {
            if (ggcVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        c7bVar.d = z;
        c7bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new c7b(context);
    }
}
