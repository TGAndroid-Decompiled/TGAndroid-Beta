package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class r3b extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        s3b s3bVar = (s3b) view;
        ImageView imageView = s3bVar.b;
        hn hnVar = s3bVar.a;
        int i4 = s3bVar.c;
        int i5 = cdcVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        s3bVar.c = i5;
        hnVar.c(cdcVar.m, z2, true);
        if (cdcVar.r) {
            i = zsb.o6;
        } else {
            i = zsb.G6;
        }
        zsb.u0(i);
        if (cdcVar.r) {
            i2 = zsb.o6;
        } else {
            i2 = zsb.G6;
        }
        xtb.U(hnVar, i2, null);
        if (cdcVar.r) {
            i3 = zsb.o6;
        } else {
            i3 = zsb.G6;
        }
        xtb.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (cdcVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(q53.h);
        } else {
            if (cdcVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        s3bVar.d = z;
        s3bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new s3b(context);
    }
}
