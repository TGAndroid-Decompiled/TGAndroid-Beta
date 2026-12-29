package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class t8b extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        u8b u8bVar = (u8b) view;
        ImageView imageView = u8bVar.b;
        vo voVar = u8bVar.a;
        int i4 = u8bVar.c;
        int i5 = v6fVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        u8bVar.c = i5;
        voVar.c(v6fVar.m, z2, true);
        if (v6fVar.r) {
            i = yle.i6;
        } else {
            i = yle.A6;
        }
        yle.t0(i);
        if (v6fVar.r) {
            i2 = yle.i6;
        } else {
            i2 = yle.A6;
        }
        ane.U(voVar, i2, null);
        if (v6fVar.r) {
            i3 = yle.i6;
        } else {
            i3 = yle.A6;
        }
        ane.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (v6fVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(i63.h);
        } else {
            if (v6fVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        u8bVar.d = z;
        u8bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new u8b(context);
    }
}
