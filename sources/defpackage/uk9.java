package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class uk9 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        vk9 vk9Var = (vk9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) sgcVar.H;
        int i = sgcVar.A;
        String str = (String) sgcVar.m;
        boolean z2 = sgcVar.e;
        la9 la9Var = vk9Var.c;
        tk9 tk9Var = vk9Var.d0;
        if (tk9Var == null || vk9Var.c0 != stargiftattributemodel.document.id) {
            vk9Var.c0 = stargiftattributemodel.document.id;
            if (tk9Var != null) {
                tk9Var.o(la9Var);
            }
            vk9Var.d0 = new qm(3, vk9Var.b0, stargiftattributemodel.document);
        }
        if (la9Var.isAttachedToWindow()) {
            vk9Var.d0.b(la9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = bm.x1(spannableStringBuilder, str, vk9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new pgc(bm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        vk9Var.k(spannableStringBuilder, 0, vk9Var.d0);
        vk9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new vk9(i, iwbVar, context);
    }
}
