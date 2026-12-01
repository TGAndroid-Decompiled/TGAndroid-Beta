package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class th9 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        uh9 uh9Var = (uh9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) cdcVar.H;
        int i = cdcVar.A;
        String str = (String) cdcVar.m;
        boolean z2 = cdcVar.e;
        vsb vsbVar = uh9Var.P;
        r69 r69Var = uh9Var.c;
        sh9 sh9Var = uh9Var.b0;
        if (sh9Var == null || uh9Var.a0 != stargiftattributepattern.document.id) {
            uh9Var.a0 = stargiftattributepattern.document.id;
            if (sh9Var != null) {
                sh9Var.o(r69Var);
            }
            ?? vlVar = new vl(3, uh9Var.W, stargiftattributepattern.document);
            uh9Var.b0 = vlVar;
            xtb.x(uh9Var, vlVar, zsb.E8, vsbVar, PorterDuff.Mode.SRC_IN);
        }
        if (r69Var.isAttachedToWindow()) {
            uh9Var.b0.b(r69Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = gl.v1(spannableStringBuilder, str, vsbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new zcc(gl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        uh9Var.j(spannableStringBuilder, 0, uh9Var.b0);
        uh9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new uh9(i, vsbVar, context);
    }
}
