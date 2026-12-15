package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class rl9 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        sl9 sl9Var = (sl9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) gicVar.H;
        int i = gicVar.A;
        String str = (String) gicVar.m;
        boolean z2 = gicVar.e;
        gb9 gb9Var = sl9Var.c;
        ql9 ql9Var = sl9Var.d0;
        if (ql9Var == null || sl9Var.c0 != stargiftattributemodel.document.id) {
            sl9Var.c0 = stargiftattributemodel.document.id;
            if (ql9Var != null) {
                ql9Var.o(gb9Var);
            }
            sl9Var.d0 = new qm(3, sl9Var.b0, stargiftattributemodel.document);
        }
        if (gb9Var.isAttachedToWindow()) {
            sl9Var.d0.b(gb9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = bm.x1(spannableStringBuilder, str, sl9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new dic(bm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        sl9Var.k(spannableStringBuilder, 0, sl9Var.d0);
        sl9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new sl9(i, yxbVar, context);
    }
}
