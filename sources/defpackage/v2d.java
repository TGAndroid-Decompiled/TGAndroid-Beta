package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
public final class v2d extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        w2d w2dVar = (w2d) view;
        CharSequence charSequence = cdcVar.o;
        String str = (String) cdcVar.m;
        long j = cdcVar.C;
        ImageView imageView = w2dVar.a;
        w2dVar.b.setText(charSequence);
        qx0 qx0Var = w2dVar.c;
        qx0Var.setText(str);
        if (TextUtils.isEmpty(charSequence)) {
            qx0Var.setTranslationY(-gl.M(14.0f));
            qx0Var.setScaleX(1.3f);
            qx0Var.setScaleY(1.3f);
        } else {
            qx0Var.setTranslationY(0.0f);
            qx0Var.setScaleX(1.0f);
            qx0Var.setScaleY(1.0f);
        }
        w2dVar.e = str;
        if (TextUtils.isEmpty(charSequence)) {
            if (!str.isEmpty() && !TextUtils.isEmpty(str)) {
                charSequence = str;
            } else {
                charSequence = "";
            }
        }
        String charSequence2 = charSequence.toString();
        vl vlVar = w2dVar.d;
        if (vlVar != null) {
            vlVar.o(imageView);
            w2dVar.d = null;
        }
        w2dVar.h = null;
        if (j != 0) {
            vl m = vl.m(yfc.t0, j, null, 1);
            w2dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(w2dVar.d);
        } else {
            ShapeDrawable b0 = zsb.b0(gl.M(6.0f), zsb.p1(0.1f, zsb.w0(null, zsb.G6, false)));
            w2dVar.h = b0;
            co2 co2Var = new co2(b0, new jj5(charSequence2));
            int M = gl.M(28.0f);
            int M2 = gl.M(28.0f);
            co2Var.h = M;
            co2Var.n = M2;
            imageView.setImageDrawable(co2Var);
        }
        w2dVar.f = z;
        w2dVar.invalidate();
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new w2d(context);
    }
}
