package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class v1b extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        w1b w1bVar = (w1b) view;
        ImageView imageView = w1bVar.b;
        xo xoVar = w1bVar.a;
        int i4 = w1bVar.c;
        int i5 = affVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        w1bVar.c = i5;
        xoVar.c(affVar.m, z2, true);
        if (affVar.r) {
            i = ave.i6;
        } else {
            i = ave.A6;
        }
        ave.t0(i);
        if (affVar.r) {
            i2 = ave.i6;
        } else {
            i2 = ave.A6;
        }
        bwe.U(xoVar, i2, null);
        if (affVar.r) {
            i3 = ave.i6;
        } else {
            i3 = ave.A6;
        }
        bwe.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (affVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(t43.h);
        } else {
            if (affVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        w1bVar.d = z;
        w1bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new w1b(context);
    }
}
