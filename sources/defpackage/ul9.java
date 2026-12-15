package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class ul9 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        vl9 vl9Var = (vl9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) kicVar.H;
        int i = kicVar.A;
        String str = (String) kicVar.m;
        boolean z2 = kicVar.e;
        jb9 jb9Var = vl9Var.c;
        tl9 tl9Var = vl9Var.d0;
        if (tl9Var == null || vl9Var.c0 != stargiftattributemodel.document.id) {
            vl9Var.c0 = stargiftattributemodel.document.id;
            if (tl9Var != null) {
                tl9Var.o(jb9Var);
            }
            vl9Var.d0 = new qm(3, vl9Var.b0, stargiftattributemodel.document);
        }
        if (jb9Var.isAttachedToWindow()) {
            vl9Var.d0.b(jb9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = bm.x1(spannableStringBuilder, str, vl9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new hic(bm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        vl9Var.k(spannableStringBuilder, 0, vl9Var.d0);
        vl9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new vl9(i, cybVar, context);
    }
}
