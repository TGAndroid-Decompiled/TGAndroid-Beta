package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class ji9 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ki9 ki9Var = (ki9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) cecVar.H;
        int i = cecVar.A;
        String str = (String) cecVar.m;
        boolean z2 = cecVar.e;
        o79 o79Var = ki9Var.c;
        ii9 ii9Var = ki9Var.b0;
        if (ii9Var == null || ki9Var.a0 != stargiftattributemodel.document.id) {
            ki9Var.a0 = stargiftattributemodel.document.id;
            if (ii9Var != null) {
                ii9Var.o(o79Var);
            }
            ki9Var.b0 = new em(3, ki9Var.W, stargiftattributemodel.document);
        }
        if (o79Var.isAttachedToWindow()) {
            ki9Var.b0.b(o79Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = pl.w1(spannableStringBuilder, str, ki9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new zdc(pl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        ki9Var.j(spannableStringBuilder, 0, ki9Var.b0);
        ki9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new ki9(i, stbVar, context);
    }
}
