package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class at9 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        bt9 bt9Var = (bt9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) yrcVar.H;
        int i = yrcVar.A;
        String str = (String) yrcVar.m;
        boolean z2 = yrcVar.e;
        bt9Var.getClass();
        ShapeDrawable I = d7c.I(cn.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        SpannableStringBuilder spannableStringBuilder = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = cn.y1(spannableStringBuilder, str, bt9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new vrc(cn.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        bt9Var.k(spannableStringBuilder, 0, I);
        bt9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        c8 c8Var = new c8(0, z6cVar, context, false, false);
        c8Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        c8Var.c(d7c.y8, d7c.z8);
        c8Var.h(-1, PorterDuff.Mode.MULTIPLY);
        c8Var.c.setTranslationX(cn.M(2.0f));
        c8Var.a(2);
        c8Var.setBackground(null);
        return c8Var;
    }
}
