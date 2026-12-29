package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
public final class tyf extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        uyf uyfVar = (uyf) view;
        CharSequence charSequence = v6fVar.o;
        String str = (String) v6fVar.m;
        long j = v6fVar.C;
        ImageView imageView = uyfVar.a;
        uyfVar.b.setText(charSequence);
        vy0 vy0Var = uyfVar.c;
        vy0Var.setText(str);
        if (TextUtils.isEmpty(charSequence)) {
            vy0Var.setTranslationY(-nm.M(14.0f));
            vy0Var.setScaleX(1.3f);
            vy0Var.setScaleY(1.3f);
        } else {
            vy0Var.setTranslationY(0.0f);
            vy0Var.setScaleX(1.0f);
            vy0Var.setScaleY(1.0f);
        }
        uyfVar.e = str;
        if (TextUtils.isEmpty(charSequence)) {
            if (!str.isEmpty() && !TextUtils.isEmpty(str)) {
                charSequence = str;
            } else {
                charSequence = "";
            }
        }
        String charSequence2 = charSequence.toString();
        cn cnVar = uyfVar.d;
        if (cnVar != null) {
            cnVar.o(imageView);
            uyfVar.d = null;
        }
        uyfVar.h = null;
        if (j != 0) {
            cn m = cn.m(t9f.w0, j, null, 1);
            uyfVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(uyfVar.d);
        } else {
            ShapeDrawable Z = yle.Z(nm.M(6.0f), yle.q1(0.1f, yle.v0(null, yle.A6, false)));
            uyfVar.h = Z;
            wo2 wo2Var = new wo2(Z, new zm5(charSequence2));
            int M = nm.M(28.0f);
            int M2 = nm.M(28.0f);
            wo2Var.h = M;
            wo2Var.n = M2;
            imageView.setImageDrawable(wo2Var);
        }
        uyfVar.f = z;
        uyfVar.invalidate();
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new uyf(context);
    }
}
