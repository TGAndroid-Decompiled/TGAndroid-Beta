package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class f7b extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        g7b g7bVar = (g7b) view;
        ImageView imageView = g7bVar.b;
        io ioVar = g7bVar.a;
        int i4 = g7bVar.c;
        int i5 = sgcVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        g7bVar.c = i5;
        ioVar.c(sgcVar.m, z2, true);
        if (sgcVar.r) {
            i = nwb.o6;
        } else {
            i = nwb.G6;
        }
        nwb.v0(i);
        if (sgcVar.r) {
            i2 = nwb.o6;
        } else {
            i2 = nwb.G6;
        }
        lxb.U(ioVar, i2, null);
        if (sgcVar.r) {
            i3 = nwb.o6;
        } else {
            i3 = nwb.G6;
        }
        lxb.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (sgcVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(t63.h);
        } else {
            if (sgcVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        g7bVar.d = z;
        g7bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new g7b(context);
    }
}
