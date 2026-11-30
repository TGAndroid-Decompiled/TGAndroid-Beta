package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class k1b extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        l1b l1bVar = (l1b) view;
        ImageView imageView = l1bVar.b;
        hn hnVar = l1bVar.a;
        int i4 = l1bVar.c;
        int i5 = tacVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        l1bVar.c = i5;
        hnVar.c(tacVar.m, z2, true);
        if (tacVar.r) {
            i = pqb.o6;
        } else {
            i = pqb.G6;
        }
        pqb.u0(i);
        if (tacVar.r) {
            i2 = pqb.o6;
        } else {
            i2 = pqb.G6;
        }
        nrb.U(hnVar, i2, null);
        if (tacVar.r) {
            i3 = pqb.o6;
        } else {
            i3 = pqb.G6;
        }
        nrb.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (tacVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(t43.h);
        } else {
            if (tacVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        l1bVar.d = z;
        l1bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new l1b(context);
    }
}
