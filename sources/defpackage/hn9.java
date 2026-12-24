package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class hn9 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        in9 in9Var = (in9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) ykcVar.H;
        int i = ykcVar.A;
        String str = (String) ykcVar.m;
        boolean z2 = ykcVar.e;
        in9Var.getClass();
        ShapeDrawable I = p0c.I(bm.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        SpannableStringBuilder spannableStringBuilder = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = bm.y1(spannableStringBuilder, str, in9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new vkc(bm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        in9Var.k(spannableStringBuilder, 0, I);
        in9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        c8 c8Var = new c8(0, k0cVar, context, false, false);
        c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        c8Var.c(p0c.y8, p0c.z8);
        c8Var.h(-1, PorterDuff.Mode.MULTIPLY);
        c8Var.c.setTranslationX(bm.M(2.0f));
        c8Var.a(2);
        c8Var.setBackground(null);
        return c8Var;
    }
}
