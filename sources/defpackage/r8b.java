package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class r8b extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        s8b s8bVar = (s8b) view;
        ImageView imageView = s8bVar.b;
        jo joVar = s8bVar.a;
        int i4 = s8bVar.c;
        int i5 = iicVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        s8bVar.c = i5;
        joVar.c(iicVar.m, z2, true);
        if (iicVar.r) {
            i = eyb.i6;
        } else {
            i = eyb.A6;
        }
        eyb.t0(i);
        if (iicVar.r) {
            i2 = eyb.i6;
        } else {
            i2 = eyb.A6;
        }
        gzb.U(joVar, i2, null);
        if (iicVar.r) {
            i3 = eyb.i6;
        } else {
            i3 = eyb.A6;
        }
        gzb.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (iicVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(f73.h);
        } else {
            if (iicVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        s8bVar.d = z;
        s8bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new s8b(context);
    }
}
