package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class mi9 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ni9 ni9Var = (ni9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) cecVar.H;
        int i = cecVar.A;
        String str = (String) cecVar.m;
        boolean z2 = cecVar.e;
        stb stbVar = ni9Var.P;
        o79 o79Var = ni9Var.c;
        li9 li9Var = ni9Var.b0;
        if (li9Var == null || ni9Var.a0 != stargiftattributepattern.document.id) {
            ni9Var.a0 = stargiftattributepattern.document.id;
            if (li9Var != null) {
                li9Var.o(o79Var);
            }
            ?? emVar = new em(3, ni9Var.W, stargiftattributepattern.document);
            ni9Var.b0 = emVar;
            uub.x(ni9Var, emVar, wtb.E8, stbVar, PorterDuff.Mode.SRC_IN);
        }
        if (o79Var.isAttachedToWindow()) {
            ni9Var.b0.b(o79Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = pl.w1(spannableStringBuilder, str, stbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new zdc(pl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        ni9Var.j(spannableStringBuilder, 0, ni9Var.b0);
        ni9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new ni9(i, stbVar, context);
    }
}
