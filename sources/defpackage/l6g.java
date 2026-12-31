package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
public final class l6g extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        m6g m6gVar = (m6g) view;
        CharSequence charSequence = affVar.o;
        String str = (String) affVar.m;
        long j = affVar.C;
        ImageView imageView = m6gVar.a;
        m6gVar.b.setText(charSequence);
        ky0 ky0Var = m6gVar.c;
        ky0Var.setText(str);
        if (TextUtils.isEmpty(charSequence)) {
            ky0Var.setTranslationY(-pm.M(14.0f));
            ky0Var.setScaleX(1.3f);
            ky0Var.setScaleY(1.3f);
        } else {
            ky0Var.setTranslationY(0.0f);
            ky0Var.setScaleX(1.0f);
            ky0Var.setScaleY(1.0f);
        }
        m6gVar.e = str;
        if (TextUtils.isEmpty(charSequence)) {
            if (!str.isEmpty() && !TextUtils.isEmpty(str)) {
                charSequence = str;
            } else {
                charSequence = "";
            }
        }
        String charSequence2 = charSequence.toString();
        en enVar = m6gVar.d;
        if (enVar != null) {
            enVar.o(imageView);
            m6gVar.d = null;
        }
        m6gVar.h = null;
        if (j != 0) {
            en m = en.m(zhf.w0, j, null, 1);
            m6gVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(m6gVar.d);
        } else {
            ShapeDrawable Z = ave.Z(pm.M(6.0f), ave.q1(0.1f, ave.v0(null, ave.A6, false)));
            m6gVar.h = Z;
            in2 in2Var = new in2(Z, new vj5(charSequence2));
            int M = pm.M(28.0f);
            int M2 = pm.M(28.0f);
            in2Var.h = M;
            in2Var.n = M2;
            imageView.setImageDrawable(in2Var);
        }
        m6gVar.f = z;
        m6gVar.invalidate();
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new m6g(context);
    }
}
