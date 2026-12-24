package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class tn9 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        un9 un9Var = (un9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) ykcVar.H;
        int i = ykcVar.A;
        String str = (String) ykcVar.m;
        boolean z2 = ykcVar.e;
        k0c k0cVar = un9Var.P;
        fd9 fd9Var = un9Var.c;
        sn9 sn9Var = un9Var.d0;
        if (sn9Var == null || un9Var.c0 != stargiftattributepattern.document.id) {
            un9Var.c0 = stargiftattributepattern.document.id;
            if (sn9Var != null) {
                sn9Var.o(fd9Var);
            }
            ?? qmVar = new qm(3, un9Var.b0, stargiftattributepattern.document);
            un9Var.d0 = qmVar;
            r1c.x(un9Var, qmVar, p0c.y8, k0cVar, PorterDuff.Mode.SRC_IN);
        }
        if (fd9Var.isAttachedToWindow()) {
            un9Var.d0.b(fd9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = bm.y1(spannableStringBuilder, str, k0cVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new vkc(bm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        un9Var.k(spannableStringBuilder, 0, un9Var.d0);
        un9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new un9(i, k0cVar, context);
    }
}
