package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
public final class o4f extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        p4f p4fVar = (p4f) view;
        CharSequence charSequence = lceVar.o;
        String str = (String) lceVar.m;
        long j = lceVar.C;
        ImageView imageView = p4fVar.a;
        p4fVar.b.setText(charSequence);
        vz0 vz0Var = p4fVar.c;
        vz0Var.setText(str);
        if (TextUtils.isEmpty(charSequence)) {
            vz0Var.setTranslationY(-an.M(14.0f));
            vz0Var.setScaleX(1.3f);
            vz0Var.setScaleY(1.3f);
        } else {
            vz0Var.setTranslationY(0.0f);
            vz0Var.setScaleX(1.0f);
            vz0Var.setScaleY(1.0f);
        }
        p4fVar.e = str;
        if (TextUtils.isEmpty(charSequence)) {
            if (!str.isEmpty() && !TextUtils.isEmpty(str)) {
                charSequence = str;
            } else {
                charSequence = "";
            }
        }
        String charSequence2 = charSequence.toString();
        pn pnVar = p4fVar.d;
        if (pnVar != null) {
            pnVar.o(imageView);
            p4fVar.d = null;
        }
        p4fVar.h = null;
        if (j != 0) {
            pn m = pn.m(mfe.w0, j, null, 1);
            p4fVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(p4fVar.d);
        } else {
            ShapeDrawable Z = ord.Z(an.M(6.0f), ord.q1(0.1f, ord.v0(null, ord.A6, false)));
            p4fVar.h = Z;
            kr2 kr2Var = new kr2(Z, new ms5(charSequence2));
            int M = an.M(28.0f);
            int M2 = an.M(28.0f);
            kr2Var.h = M;
            kr2Var.n = M2;
            imageView.setImageDrawable(kr2Var);
        }
        p4fVar.f = z;
        p4fVar.invalidate();
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new p4f(context);
    }
}
