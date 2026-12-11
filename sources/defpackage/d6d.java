package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
public final class d6d extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        e6d e6dVar = (e6d) view;
        CharSequence charSequence = ggcVar.o;
        String str = (String) ggcVar.m;
        long j = ggcVar.C;
        ImageView imageView = e6dVar.a;
        e6dVar.b.setText(charSequence);
        ny0 ny0Var = e6dVar.c;
        ny0Var.setText(str);
        if (TextUtils.isEmpty(charSequence)) {
            ny0Var.setTranslationY(-am.M(14.0f));
            ny0Var.setScaleX(1.3f);
            ny0Var.setScaleY(1.3f);
        } else {
            ny0Var.setTranslationY(0.0f);
            ny0Var.setScaleX(1.0f);
            ny0Var.setScaleY(1.0f);
        }
        e6dVar.e = str;
        if (TextUtils.isEmpty(charSequence)) {
            if (!str.isEmpty() && !TextUtils.isEmpty(str)) {
                charSequence = str;
            } else {
                charSequence = "";
            }
        }
        String charSequence2 = charSequence.toString();
        pm pmVar = e6dVar.d;
        if (pmVar != null) {
            pmVar.o(imageView);
            e6dVar.d = null;
        }
        e6dVar.h = null;
        if (j != 0) {
            pm m = pm.m(djc.t0, j, null, 1);
            e6dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(e6dVar.d);
        } else {
            ShapeDrawable b0 = jwb.b0(am.M(6.0f), jwb.r1(0.1f, jwb.x0(null, jwb.G6, false)));
            e6dVar.h = b0;
            zo2 zo2Var = new zo2(b0, new wl5(charSequence2));
            int M = am.M(28.0f);
            int M2 = am.M(28.0f);
            zo2Var.h = M;
            zo2Var.n = M2;
            imageView.setImageDrawable(zo2Var);
        }
        e6dVar.f = z;
        e6dVar.invalidate();
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new e6d(context);
    }
}
