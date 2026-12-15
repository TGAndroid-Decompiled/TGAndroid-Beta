package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class vl9 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        wl9 wl9Var = (wl9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) iicVar.H;
        int i = iicVar.A;
        String str = (String) iicVar.m;
        boolean z2 = iicVar.e;
        ayb aybVar = wl9Var.P;
        hb9 hb9Var = wl9Var.c;
        ul9 ul9Var = wl9Var.d0;
        if (ul9Var == null || wl9Var.c0 != stargiftattributepattern.document.id) {
            wl9Var.c0 = stargiftattributepattern.document.id;
            if (ul9Var != null) {
                ul9Var.o(hb9Var);
            }
            ?? qmVar = new qm(3, wl9Var.b0, stargiftattributepattern.document);
            wl9Var.d0 = qmVar;
            gzb.x(wl9Var, qmVar, eyb.y8, aybVar, PorterDuff.Mode.SRC_IN);
        }
        if (hb9Var.isAttachedToWindow()) {
            wl9Var.d0.b(hb9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = bm.x1(spannableStringBuilder, str, aybVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new fic(bm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        wl9Var.k(spannableStringBuilder, 0, wl9Var.d0);
        wl9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new wl9(i, aybVar, context);
    }
}
