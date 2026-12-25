package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class it9 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        jt9 jt9Var = (jt9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) yrcVar.H;
        int i = yrcVar.A;
        String str = (String) yrcVar.m;
        boolean z2 = yrcVar.e;
        yi9 yi9Var = jt9Var.c;
        ht9 ht9Var = jt9Var.g0;
        if (ht9Var == null || jt9Var.f0 != stargiftattributemodel.document.id) {
            jt9Var.f0 = stargiftattributemodel.document.id;
            if (ht9Var != null) {
                ht9Var.o(yi9Var);
            }
            jt9Var.g0 = new rn(3, jt9Var.e0, stargiftattributemodel.document);
        }
        if (yi9Var.isAttachedToWindow()) {
            jt9Var.g0.b(yi9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = cn.y1(spannableStringBuilder, str, jt9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new vrc(cn.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        jt9Var.k(spannableStringBuilder, 0, jt9Var.g0);
        jt9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new jt9(i, z6cVar, context);
    }
}
