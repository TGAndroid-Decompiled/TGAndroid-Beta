package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class a7b extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        b7b b7bVar = (b7b) view;
        ImageView imageView = b7bVar.b;
        vo voVar = b7bVar.a;
        int i4 = b7bVar.c;
        int i5 = d3fVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        b7bVar.c = i5;
        voVar.c(d3fVar.m, z2, true);
        if (d3fVar.r) {
            i = aje.i6;
        } else {
            i = aje.A6;
        }
        aje.t0(i);
        if (d3fVar.r) {
            i2 = aje.i6;
        } else {
            i2 = aje.A6;
        }
        cke.U(voVar, i2, null);
        if (d3fVar.r) {
            i3 = aje.i6;
        } else {
            i3 = aje.A6;
        }
        cke.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (d3fVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(h63.h);
        } else {
            if (d3fVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        b7bVar.d = z;
        b7bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new b7b(context);
    }
}
