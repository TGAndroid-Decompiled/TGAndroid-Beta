package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class q2b extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        r2b r2bVar = (r2b) view;
        ImageView imageView = r2bVar.b;
        in inVar = r2bVar.a;
        int i4 = r2bVar.c;
        int i5 = accVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        r2bVar.c = i5;
        inVar.c(accVar.m, z2, true);
        if (accVar.r) {
            i = xrb.o6;
        } else {
            i = xrb.G6;
        }
        xrb.u0(i);
        if (accVar.r) {
            i2 = xrb.o6;
        } else {
            i2 = xrb.G6;
        }
        vsb.U(inVar, i2, null);
        if (accVar.r) {
            i3 = xrb.o6;
        } else {
            i3 = xrb.G6;
        }
        vsb.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (accVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(v43.h);
        } else {
            if (accVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        r2bVar.d = z;
        r2bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new r2b(context);
    }
}
