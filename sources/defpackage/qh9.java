package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class qh9 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        rh9 rh9Var = (rh9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) cdcVar.H;
        int i = cdcVar.A;
        String str = (String) cdcVar.m;
        boolean z2 = cdcVar.e;
        r69 r69Var = rh9Var.c;
        ph9 ph9Var = rh9Var.b0;
        if (ph9Var == null || rh9Var.a0 != stargiftattributemodel.document.id) {
            rh9Var.a0 = stargiftattributemodel.document.id;
            if (ph9Var != null) {
                ph9Var.o(r69Var);
            }
            rh9Var.b0 = new vl(3, rh9Var.W, stargiftattributemodel.document);
        }
        if (r69Var.isAttachedToWindow()) {
            rh9Var.b0.b(r69Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = gl.v1(spannableStringBuilder, str, rh9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new zcc(gl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        rh9Var.j(spannableStringBuilder, 0, rh9Var.b0);
        rh9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new rh9(i, vsbVar, context);
    }
}
