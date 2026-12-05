package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class a6b extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        b6b b6bVar = (b6b) view;
        ImageView imageView = b6bVar.b;
        vn vnVar = b6bVar.a;
        int i4 = b6bVar.c;
        int i5 = rfcVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        b6bVar.c = i5;
        vnVar.c(rfcVar.m, z2, true);
        if (rfcVar.r) {
            i = lvb.o6;
        } else {
            i = lvb.G6;
        }
        lvb.u0(i);
        if (rfcVar.r) {
            i2 = lvb.o6;
        } else {
            i2 = lvb.G6;
        }
        jwb.U(vnVar, i2, null);
        if (rfcVar.r) {
            i3 = lvb.o6;
        } else {
            i3 = lvb.G6;
        }
        jwb.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (rfcVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(j63.h);
        } else {
            if (rfcVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        b6bVar.d = z;
        b6bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new b6b(context);
    }
}
