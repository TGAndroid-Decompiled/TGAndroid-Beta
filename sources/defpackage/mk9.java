package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class mk9 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        nk9 nk9Var = (nk9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) ggcVar.H;
        int i = ggcVar.A;
        String str = (String) ggcVar.m;
        boolean z2 = ggcVar.e;
        ca9 ca9Var = nk9Var.c;
        lk9 lk9Var = nk9Var.d0;
        if (lk9Var == null || nk9Var.c0 != stargiftattributemodel.document.id) {
            nk9Var.c0 = stargiftattributemodel.document.id;
            if (lk9Var != null) {
                lk9Var.o(ca9Var);
            }
            nk9Var.d0 = new pm(3, nk9Var.b0, stargiftattributemodel.document);
        }
        if (ca9Var.isAttachedToWindow()) {
            nk9Var.d0.b(ca9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = am.x1(spannableStringBuilder, str, nk9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new dgc(am.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        nk9Var.k(spannableStringBuilder, 0, nk9Var.d0);
        nk9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new nk9(i, ewbVar, context);
    }
}
