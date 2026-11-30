package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class if9 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        jf9 jf9Var = (jf9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) tacVar.H;
        int i = tacVar.A;
        String str = (String) tacVar.m;
        boolean z2 = tacVar.e;
        m49 m49Var = jf9Var.c;
        hf9 hf9Var = jf9Var.b0;
        if (hf9Var == null || jf9Var.a0 != stargiftattributemodel.document.id) {
            jf9Var.a0 = stargiftattributemodel.document.id;
            if (hf9Var != null) {
                hf9Var.o(m49Var);
            }
            jf9Var.b0 = new vl(3, jf9Var.W, stargiftattributemodel.document);
        }
        if (m49Var.isAttachedToWindow()) {
            jf9Var.b0.b(m49Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = gl.v1(spannableStringBuilder, str, jf9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new qac(gl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        jf9Var.j(spannableStringBuilder, 0, jf9Var.b0);
        jf9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new jf9(i, kqbVar, context);
    }
}
