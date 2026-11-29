package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class q1b extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        r1b r1bVar = (r1b) view;
        ImageView imageView = r1bVar.b;
        jo joVar = r1bVar.a;
        int i4 = r1bVar.c;
        int i5 = ebcVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        r1bVar.c = i5;
        joVar.c(ebcVar.m, z2, true);
        if (ebcVar.r) {
            i = brb.o6;
        } else {
            i = brb.G6;
        }
        brb.u0(i);
        if (ebcVar.r) {
            i2 = brb.o6;
        } else {
            i2 = brb.G6;
        }
        asb.U(joVar, i2, null);
        if (ebcVar.r) {
            i3 = brb.o6;
        } else {
            i3 = brb.G6;
        }
        asb.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (ebcVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(r53.h);
        } else {
            if (ebcVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        r1bVar.d = z;
        r1bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new r1b(context);
    }
}
