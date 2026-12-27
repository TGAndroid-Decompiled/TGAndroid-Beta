package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class ut9 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        vt9 vt9Var = (vt9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) lceVar.H;
        int i = lceVar.A;
        String str = (String) lceVar.m;
        boolean z2 = lceVar.e;
        vt9Var.getClass();
        ShapeDrawable I = ord.I(an.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        SpannableStringBuilder spannableStringBuilder = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = an.y1(spannableStringBuilder, str, vt9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new ice(an.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        vt9Var.k(spannableStringBuilder, 0, I);
        vt9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        c8 c8Var = new c8(0, krdVar, context, false, false);
        c8Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        c8Var.c(ord.y8, ord.z8);
        c8Var.h(-1, PorterDuff.Mode.MULTIPLY);
        c8Var.c.setTranslationX(an.M(2.0f));
        c8Var.a(2);
        c8Var.setBackground(null);
        return c8Var;
    }
}
