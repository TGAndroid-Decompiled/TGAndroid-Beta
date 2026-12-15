package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class sl9 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        tl9 tl9Var = (tl9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) iicVar.H;
        int i = iicVar.A;
        String str = (String) iicVar.m;
        boolean z2 = iicVar.e;
        hb9 hb9Var = tl9Var.c;
        rl9 rl9Var = tl9Var.d0;
        if (rl9Var == null || tl9Var.c0 != stargiftattributemodel.document.id) {
            tl9Var.c0 = stargiftattributemodel.document.id;
            if (rl9Var != null) {
                rl9Var.o(hb9Var);
            }
            tl9Var.d0 = new qm(3, tl9Var.b0, stargiftattributemodel.document);
        }
        if (hb9Var.isAttachedToWindow()) {
            tl9Var.d0.b(hb9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = bm.x1(spannableStringBuilder, str, tl9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new fic(bm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        tl9Var.k(spannableStringBuilder, 0, tl9Var.d0);
        tl9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new tl9(i, aybVar, context);
    }
}
