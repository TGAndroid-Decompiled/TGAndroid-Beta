package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class ul9 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        vl9 vl9Var = (vl9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) gicVar.H;
        int i = gicVar.A;
        String str = (String) gicVar.m;
        boolean z2 = gicVar.e;
        yxb yxbVar = vl9Var.P;
        gb9 gb9Var = vl9Var.c;
        tl9 tl9Var = vl9Var.d0;
        if (tl9Var == null || vl9Var.c0 != stargiftattributepattern.document.id) {
            vl9Var.c0 = stargiftattributepattern.document.id;
            if (tl9Var != null) {
                tl9Var.o(gb9Var);
            }
            ?? qmVar = new qm(3, vl9Var.b0, stargiftattributepattern.document);
            vl9Var.d0 = qmVar;
            ezb.x(vl9Var, qmVar, cyb.y8, yxbVar, PorterDuff.Mode.SRC_IN);
        }
        if (gb9Var.isAttachedToWindow()) {
            vl9Var.d0.b(gb9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = bm.x1(spannableStringBuilder, str, yxbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new dic(bm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        vl9Var.k(spannableStringBuilder, 0, vl9Var.d0);
        vl9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new vl9(i, yxbVar, context);
    }
}
