package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class n8b extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        o8b o8bVar = (o8b) view;
        ImageView imageView = o8bVar.b;
        jo joVar = o8bVar.a;
        int i4 = o8bVar.c;
        int i5 = zhcVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        o8bVar.c = i5;
        joVar.c(zhcVar.m, z2, true);
        if (zhcVar.r) {
            i = vxb.i6;
        } else {
            i = vxb.A6;
        }
        vxb.t0(i);
        if (zhcVar.r) {
            i2 = vxb.i6;
        } else {
            i2 = vxb.A6;
        }
        xyb.U(joVar, i2, null);
        if (zhcVar.r) {
            i3 = vxb.i6;
        } else {
            i3 = vxb.A6;
        }
        xyb.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (zhcVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(f73.h);
        } else {
            if (zhcVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        o8bVar.d = z;
        o8bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new o8b(context);
    }
}
