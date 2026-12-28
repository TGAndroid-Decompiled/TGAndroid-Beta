package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
public final class pk9 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        qk9 qk9Var = (qk9) view;
        rpc rpcVar = (rpc) d3fVar.H;
        int i = d3fVar.A;
        String str = (String) d3fVar.m;
        boolean z2 = d3fVar.e;
        qk9Var.getClass();
        ShapeDrawable I = aje.I(nm.M(20.0f), rpcVar.center_color | (-16777216));
        SpannableStringBuilder spannableStringBuilder = rpcVar.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = nm.y1(spannableStringBuilder, str, qk9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new a3f(nm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        qk9Var.k(spannableStringBuilder, 0, I);
        qk9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        a8 a8Var = new a8(0, wieVar, context, false, false);
        a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        a8Var.c(aje.y8, aje.z8);
        a8Var.h(-1, PorterDuff.Mode.MULTIPLY);
        a8Var.c.setTranslationX(nm.M(2.0f));
        a8Var.a(2);
        a8Var.setBackground(null);
        return a8Var;
    }
}
