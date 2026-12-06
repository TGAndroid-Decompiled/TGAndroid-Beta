package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class ak9 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        bk9 bk9Var = (bk9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) yfcVar.H;
        int i = yfcVar.A;
        String str = (String) yfcVar.m;
        boolean z2 = yfcVar.e;
        g99 g99Var = bk9Var.c;
        zj9 zj9Var = bk9Var.d0;
        if (zj9Var == null || bk9Var.c0 != stargiftattributemodel.document.id) {
            bk9Var.c0 = stargiftattributemodel.document.id;
            if (zj9Var != null) {
                zj9Var.o(g99Var);
            }
            bk9Var.d0 = new jm(3, bk9Var.b0, stargiftattributemodel.document);
        }
        if (g99Var.isAttachedToWindow()) {
            bk9Var.d0.b(g99Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = ul.w1(spannableStringBuilder, str, bk9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new vfc(ul.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        bk9Var.k(spannableStringBuilder, 0, bk9Var.d0);
        bk9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new bk9(i, nvbVar, context);
    }
}
