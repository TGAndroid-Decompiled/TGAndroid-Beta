package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
public final class al9 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        bl9 bl9Var = (bl9) view;
        xpc xpcVar = (xpc) d3fVar.H;
        int i = d3fVar.A;
        String str = (String) d3fVar.m;
        boolean z2 = d3fVar.e;
        wie wieVar = bl9Var.S;
        sa9 sa9Var = bl9Var.c;
        zk9 zk9Var = bl9Var.g0;
        if (zk9Var == null || bl9Var.f0 != xpcVar.document.id) {
            bl9Var.f0 = xpcVar.document.id;
            if (zk9Var != null) {
                zk9Var.o(sa9Var);
            }
            ?? cnVar = new cn(3, bl9Var.e0, xpcVar.document);
            bl9Var.g0 = cnVar;
            cke.x(bl9Var, cnVar, aje.y8, wieVar, PorterDuff.Mode.SRC_IN);
        }
        if (sa9Var.isAttachedToWindow()) {
            bl9Var.g0.b(sa9Var);
        }
        SpannableStringBuilder spannableStringBuilder = xpcVar.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = nm.y1(spannableStringBuilder, str, wieVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new a3f(nm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        bl9Var.k(spannableStringBuilder, 0, bl9Var.g0);
        bl9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new bl9(i, wieVar, context);
    }
}
