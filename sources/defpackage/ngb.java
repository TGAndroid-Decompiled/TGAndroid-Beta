package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class ngb extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        ogb ogbVar = (ogb) view;
        ImageView imageView = ogbVar.b;
        ko koVar = ogbVar.a;
        int i4 = ogbVar.c;
        int i5 = zqcVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        ogbVar.c = i5;
        koVar.c(zqcVar.m, z2, true);
        if (zqcVar.r) {
            i = j6c.i6;
        } else {
            i = j6c.A6;
        }
        j6c.t0(i);
        if (zqcVar.r) {
            i2 = j6c.i6;
        } else {
            i2 = j6c.A6;
        }
        m7c.U(koVar, i2, null);
        if (zqcVar.r) {
            i3 = j6c.i6;
        } else {
            i3 = j6c.A6;
        }
        m7c.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (zqcVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(i83.h);
        } else {
            if (zqcVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        ogbVar.d = z;
        ogbVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new ogb(context);
    }
}
