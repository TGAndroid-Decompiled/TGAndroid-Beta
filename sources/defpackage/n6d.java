package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
public final class n6d extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        o6d o6dVar = (o6d) view;
        CharSequence charSequence = sgcVar.o;
        String str = (String) sgcVar.m;
        long j = sgcVar.C;
        ImageView imageView = o6dVar.a;
        o6dVar.b.setText(charSequence);
        ny0 ny0Var = o6dVar.c;
        ny0Var.setText(str);
        if (TextUtils.isEmpty(charSequence)) {
            ny0Var.setTranslationY(-bm.M(14.0f));
            ny0Var.setScaleX(1.3f);
            ny0Var.setScaleY(1.3f);
        } else {
            ny0Var.setTranslationY(0.0f);
            ny0Var.setScaleX(1.0f);
            ny0Var.setScaleY(1.0f);
        }
        o6dVar.e = str;
        if (TextUtils.isEmpty(charSequence)) {
            if (!str.isEmpty() && !TextUtils.isEmpty(str)) {
                charSequence = str;
            } else {
                charSequence = "";
            }
        }
        String charSequence2 = charSequence.toString();
        qm qmVar = o6dVar.d;
        if (qmVar != null) {
            qmVar.o(imageView);
            o6dVar.d = null;
        }
        o6dVar.h = null;
        if (j != 0) {
            qm m = qm.m(njc.t0, j, null, 1);
            o6dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(o6dVar.d);
        } else {
            ShapeDrawable b0 = nwb.b0(bm.M(6.0f), nwb.r1(0.1f, nwb.x0(null, nwb.G6, false)));
            o6dVar.h = b0;
            zo2 zo2Var = new zo2(b0, new xl5(charSequence2));
            int M = bm.M(28.0f);
            int M2 = bm.M(28.0f);
            zo2Var.h = M;
            zo2Var.n = M2;
            imageView.setImageDrawable(zo2Var);
        }
        o6dVar.f = z;
        o6dVar.invalidate();
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new o6d(context);
    }
}
