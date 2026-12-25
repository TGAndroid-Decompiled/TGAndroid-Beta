package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class lt9 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        mt9 mt9Var = (mt9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) yrcVar.H;
        int i = yrcVar.A;
        String str = (String) yrcVar.m;
        boolean z2 = yrcVar.e;
        z6c z6cVar = mt9Var.S;
        yi9 yi9Var = mt9Var.c;
        kt9 kt9Var = mt9Var.g0;
        if (kt9Var == null || mt9Var.f0 != stargiftattributepattern.document.id) {
            mt9Var.f0 = stargiftattributepattern.document.id;
            if (kt9Var != null) {
                kt9Var.o(yi9Var);
            }
            ?? rnVar = new rn(3, mt9Var.e0, stargiftattributepattern.document);
            mt9Var.g0 = rnVar;
            f8c.x(mt9Var, rnVar, d7c.y8, z6cVar, PorterDuff.Mode.SRC_IN);
        }
        if (yi9Var.isAttachedToWindow()) {
            mt9Var.g0.b(yi9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = cn.y1(spannableStringBuilder, str, z6cVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new vrc(cn.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        mt9Var.k(spannableStringBuilder, 0, mt9Var.g0);
        mt9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new mt9(i, z6cVar, context);
    }
}
