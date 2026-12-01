package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class th9 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        uh9 uh9Var = (uh9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) hdcVar.H;
        int i = hdcVar.A;
        String str = (String) hdcVar.m;
        boolean z2 = hdcVar.e;
        w69 w69Var = uh9Var.c;
        sh9 sh9Var = uh9Var.b0;
        if (sh9Var == null || uh9Var.a0 != stargiftattributemodel.document.id) {
            uh9Var.a0 = stargiftattributemodel.document.id;
            if (sh9Var != null) {
                sh9Var.o(w69Var);
            }
            uh9Var.b0 = new vl(3, uh9Var.W, stargiftattributemodel.document);
        }
        if (w69Var.isAttachedToWindow()) {
            uh9Var.b0.b(w69Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = gl.v1(spannableStringBuilder, str, uh9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new edc(gl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        uh9Var.j(spannableStringBuilder, 0, uh9Var.b0);
        uh9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new uh9(i, atbVar, context);
    }
}
