package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
public final class n4b extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        boolean z2;
        int i;
        int i2;
        int i3;
        o4b o4bVar = (o4b) view;
        ImageView imageView = o4bVar.b;
        un unVar = o4bVar.a;
        int i4 = o4bVar.c;
        int i5 = becVar.d;
        if (i4 == i5) {
            z2 = true;
        } else {
            z2 = false;
        }
        o4bVar.c = i5;
        unVar.c(becVar.m, z2, true);
        if (becVar.r) {
            i = wtb.o6;
        } else {
            i = wtb.G6;
        }
        wtb.u0(i);
        if (becVar.r) {
            i2 = wtb.o6;
        } else {
            i2 = wtb.G6;
        }
        uub.U(unVar, i2, null);
        if (becVar.r) {
            i3 = wtb.o6;
        } else {
            i3 = wtb.G6;
        }
        uub.s(imageView, i3, null, PorterDuff.Mode.SRC_IN);
        float f = 180.0f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (becVar.f) {
                f = 0.0f;
            }
            animate.rotation(f).setDuration(340L).setInterpolator(j63.h);
        } else {
            if (becVar.f) {
                f = 0.0f;
            }
            imageView.setRotation(f);
        }
        o4bVar.d = z;
        o4bVar.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new o4b(context);
    }
}
