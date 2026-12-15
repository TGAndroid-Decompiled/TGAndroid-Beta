package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class u8b extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        v8b v8bVar = (v8b) view;
        ImageView imageView = v8bVar.b;
        jo joVar = v8bVar.a;
        int i4 = v8bVar.c;
        int i5 = kicVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        v8bVar.c = i5;
        joVar.c(kicVar.m, z2, true);
        if (kicVar.r) {
            i = gyb.i6;
        } else {
            i = gyb.A6;
        }
        gyb.t0(i);
        if (kicVar.r) {
            i2 = gyb.i6;
        } else {
            i2 = gyb.A6;
        }
        izb.U(joVar, i2, null);
        if (kicVar.r) {
            i3 = gyb.i6;
        } else {
            i3 = gyb.A6;
        }
        izb.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (kicVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(f73.h);
        } else {
            if (kicVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        v8bVar.d = z;
        v8bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new v8b(context);
    }
}
