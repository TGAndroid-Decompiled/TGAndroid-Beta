package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class th9 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        uh9 uh9Var = (uh9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) fdcVar.H;
        int i = fdcVar.A;
        String str = (String) fdcVar.m;
        boolean z2 = fdcVar.e;
        u69 u69Var = uh9Var.c;
        sh9 sh9Var = uh9Var.b0;
        if (sh9Var == null || uh9Var.a0 != stargiftattributemodel.document.id) {
            uh9Var.a0 = stargiftattributemodel.document.id;
            if (sh9Var != null) {
                sh9Var.o(u69Var);
            }
            uh9Var.b0 = new vl(3, uh9Var.W, stargiftattributemodel.document);
        }
        if (u69Var.isAttachedToWindow()) {
            uh9Var.b0.b(u69Var);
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
            spannableStringBuilder2.setSpan(new cdc(gl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        uh9Var.j(spannableStringBuilder, 0, uh9Var.b0);
        uh9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new uh9(i, ysbVar, context);
    }
}
