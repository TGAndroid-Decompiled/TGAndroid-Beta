package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
public final class d0d extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        e0d e0dVar = (e0d) view;
        CharSequence charSequence = tacVar.o;
        String str = (String) tacVar.m;
        long j = tacVar.C;
        ImageView imageView = e0dVar.a;
        e0dVar.b.setText(charSequence);
        fx0 fx0Var = e0dVar.c;
        fx0Var.setText(str);
        if (TextUtils.isEmpty(charSequence)) {
            fx0Var.setTranslationY(-gl.M(14.0f));
            fx0Var.setScaleX(1.3f);
            fx0Var.setScaleY(1.3f);
        } else {
            fx0Var.setTranslationY(0.0f);
            fx0Var.setScaleX(1.0f);
            fx0Var.setScaleY(1.0f);
        }
        e0dVar.e = str;
        if (TextUtils.isEmpty(charSequence)) {
            if (!str.isEmpty() && !TextUtils.isEmpty(str)) {
                charSequence = str;
            } else {
                charSequence = "";
            }
        }
        String charSequence2 = charSequence.toString();
        vl vlVar = e0dVar.d;
        if (vlVar != null) {
            vlVar.o(imageView);
            e0dVar.d = null;
        }
        e0dVar.h = null;
        if (j != 0) {
            vl m = vl.m(pdc.t0, j, null, 1);
            e0dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(e0dVar.d);
        } else {
            ShapeDrawable b0 = pqb.b0(gl.M(6.0f), pqb.p1(0.1f, pqb.w0(null, pqb.G6, false)));
            e0dVar.h = b0;
            in2 in2Var = new in2(b0, new ih5(charSequence2));
            int M = gl.M(28.0f);
            int M2 = gl.M(28.0f);
            in2Var.h = M;
            in2Var.n = M2;
            imageView.setImageDrawable(in2Var);
        }
        e0dVar.f = z;
        e0dVar.invalidate();
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new e0d(context);
    }
}
