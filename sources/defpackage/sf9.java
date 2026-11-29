package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class sf9 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        tf9 tf9Var = (tf9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) ebcVar.H;
        int i = ebcVar.A;
        String str = (String) ebcVar.m;
        boolean z2 = ebcVar.e;
        t49 t49Var = tf9Var.c;
        rf9 rf9Var = tf9Var.b0;
        if (rf9Var == null || tf9Var.a0 != stargiftattributemodel.document.id) {
            tf9Var.a0 = stargiftattributemodel.document.id;
            if (rf9Var != null) {
                rf9Var.o(t49Var);
            }
            tf9Var.b0 = new wm(3, tf9Var.W, stargiftattributemodel.document);
        }
        if (t49Var.isAttachedToWindow()) {
            tf9Var.b0.b(t49Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = hm.u1(spannableStringBuilder, str, tf9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new bbc(hm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        tf9Var.j(spannableStringBuilder, 0, tf9Var.b0);
        tf9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new tf9(i, wqbVar, context);
    }
}
