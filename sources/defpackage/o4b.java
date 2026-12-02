package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class o4b extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        p4b p4bVar = (p4b) view;
        ImageView imageView = p4bVar.b;
        un unVar = p4bVar.a;
        int i4 = p4bVar.c;
        int i5 = cecVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        p4bVar.c = i5;
        unVar.c(cecVar.m, z2, true);
        if (cecVar.r) {
            i = xtb.o6;
        } else {
            i = xtb.G6;
        }
        xtb.u0(i);
        if (cecVar.r) {
            i2 = xtb.o6;
        } else {
            i2 = xtb.G6;
        }
        vub.U(unVar, i2, null);
        if (cecVar.r) {
            i3 = xtb.o6;
        } else {
            i3 = xtb.G6;
        }
        vub.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (cecVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(j63.h);
        } else {
            if (cecVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        p4bVar.d = z;
        p4bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new p4b(context);
    }
}
