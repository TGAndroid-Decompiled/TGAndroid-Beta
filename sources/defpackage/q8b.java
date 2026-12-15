package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class q8b extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        r8b r8bVar = (r8b) view;
        ImageView imageView = r8bVar.b;
        jo joVar = r8bVar.a;
        int i4 = r8bVar.c;
        int i5 = gicVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        r8bVar.c = i5;
        joVar.c(gicVar.m, z2, true);
        if (gicVar.r) {
            i = cyb.i6;
        } else {
            i = cyb.A6;
        }
        cyb.t0(i);
        if (gicVar.r) {
            i2 = cyb.i6;
        } else {
            i2 = cyb.A6;
        }
        ezb.U(joVar, i2, null);
        if (gicVar.r) {
            i3 = cyb.i6;
        } else {
            i3 = cyb.A6;
        }
        ezb.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (gicVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(f73.h);
        } else {
            if (gicVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        r8bVar.d = z;
        r8bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new r8b(context);
    }
}
