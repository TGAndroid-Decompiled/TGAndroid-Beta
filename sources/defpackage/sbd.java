package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
public final class sbd extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        tbd tbdVar = (tbd) view;
        CharSequence charSequence = ykcVar.o;
        String str = (String) ykcVar.m;
        long j = ykcVar.C;
        ImageView imageView = tbdVar.a;
        tbdVar.b.setText(charSequence);
        jy0 jy0Var = tbdVar.c;
        jy0Var.setText(str);
        if (TextUtils.isEmpty(charSequence)) {
            jy0Var.setTranslationY(-bm.M(14.0f));
            jy0Var.setScaleX(1.3f);
            jy0Var.setScaleY(1.3f);
        } else {
            jy0Var.setTranslationY(0.0f);
            jy0Var.setScaleX(1.0f);
            jy0Var.setScaleY(1.0f);
        }
        tbdVar.e = str;
        if (TextUtils.isEmpty(charSequence)) {
            if (!str.isEmpty() && !TextUtils.isEmpty(str)) {
                charSequence = str;
            } else {
                charSequence = "";
            }
        }
        String charSequence2 = charSequence.toString();
        qm qmVar = tbdVar.d;
        if (qmVar != null) {
            qmVar.o(imageView);
            tbdVar.d = null;
        }
        tbdVar.h = null;
        if (j != 0) {
            qm m = qm.m(znc.t0, j, null, 1);
            tbdVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(tbdVar.d);
        } else {
            ShapeDrawable Z = p0c.Z(bm.M(6.0f), p0c.p1(0.1f, p0c.v0(null, p0c.A6, false)));
            tbdVar.h = Z;
            jp2 jp2Var = new jp2(Z, new hn5(charSequence2));
            int M = bm.M(28.0f);
            int M2 = bm.M(28.0f);
            jp2Var.h = M;
            jp2Var.n = M2;
            imageView.setImageDrawable(jp2Var);
        }
        tbdVar.f = z;
        tbdVar.invalidate();
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new tbd(context);
    }
}
