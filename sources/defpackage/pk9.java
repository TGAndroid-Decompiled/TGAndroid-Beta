package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class pk9 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        qk9 qk9Var = (qk9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) ggcVar.H;
        int i = ggcVar.A;
        String str = (String) ggcVar.m;
        boolean z2 = ggcVar.e;
        ewb ewbVar = qk9Var.P;
        ca9 ca9Var = qk9Var.c;
        ok9 ok9Var = qk9Var.d0;
        if (ok9Var == null || qk9Var.c0 != stargiftattributepattern.document.id) {
            qk9Var.c0 = stargiftattributepattern.document.id;
            if (ok9Var != null) {
                ok9Var.o(ca9Var);
            }
            ?? pmVar = new pm(3, qk9Var.b0, stargiftattributepattern.document);
            qk9Var.d0 = pmVar;
            hxb.x(qk9Var, pmVar, jwb.E8, ewbVar, PorterDuff.Mode.SRC_IN);
        }
        if (ca9Var.isAttachedToWindow()) {
            qk9Var.d0.b(ca9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = am.x1(spannableStringBuilder, str, ewbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new dgc(am.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        qk9Var.k(spannableStringBuilder, 0, qk9Var.d0);
        qk9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new qk9(i, ewbVar, context);
    }
}
