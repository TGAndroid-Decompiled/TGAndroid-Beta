package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class dk9 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ek9 ek9Var = (ek9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) yfcVar.H;
        int i = yfcVar.A;
        String str = (String) yfcVar.m;
        boolean z2 = yfcVar.e;
        nvb nvbVar = ek9Var.P;
        g99 g99Var = ek9Var.c;
        ck9 ck9Var = ek9Var.d0;
        if (ck9Var == null || ek9Var.c0 != stargiftattributepattern.document.id) {
            ek9Var.c0 = stargiftattributepattern.document.id;
            if (ck9Var != null) {
                ck9Var.o(g99Var);
            }
            ?? jmVar = new jm(3, ek9Var.b0, stargiftattributepattern.document);
            ek9Var.d0 = jmVar;
            qwb.x(ek9Var, jmVar, svb.E8, nvbVar, PorterDuff.Mode.SRC_IN);
        }
        if (g99Var.isAttachedToWindow()) {
            ek9Var.d0.b(g99Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = ul.w1(spannableStringBuilder, str, nvbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new vfc(ul.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        ek9Var.k(spannableStringBuilder, 0, ek9Var.d0);
        ek9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new ek9(i, nvbVar, context);
    }
}
