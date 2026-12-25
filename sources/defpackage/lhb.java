package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class lhb extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        mhb mhbVar = (mhb) view;
        ImageView imageView = mhbVar.b;
        kp kpVar = mhbVar.a;
        int i4 = mhbVar.c;
        int i5 = yrcVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        mhbVar.c = i5;
        kpVar.c(yrcVar.m, z2, true);
        if (yrcVar.r) {
            i = d7c.i6;
        } else {
            i = d7c.A6;
        }
        d7c.t0(i);
        if (yrcVar.r) {
            i2 = d7c.i6;
        } else {
            i2 = d7c.A6;
        }
        f8c.U(kpVar, i2, null);
        if (yrcVar.r) {
            i3 = d7c.i6;
        } else {
            i3 = d7c.A6;
        }
        f8c.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (yrcVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(k93.h);
        } else {
            if (yrcVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        mhbVar.d = z;
        mhbVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new mhb(context);
    }
}
