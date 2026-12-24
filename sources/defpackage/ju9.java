package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class ju9 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ku9 ku9Var = (ku9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) htcVar.H;
        int i = htcVar.A;
        String str = (String) htcVar.m;
        boolean z2 = htcVar.e;
        yj9 yj9Var = ku9Var.c;
        iu9 iu9Var = ku9Var.g0;
        if (iu9Var == null || ku9Var.f0 != stargiftattributemodel.document.id) {
            ku9Var.f0 = stargiftattributemodel.document.id;
            if (iu9Var != null) {
                iu9Var.o(yj9Var);
            }
            ku9Var.g0 = new rn(3, ku9Var.e0, stargiftattributemodel.document);
        }
        if (yj9Var.isAttachedToWindow()) {
            ku9Var.g0.b(yj9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = cn.y1(spannableStringBuilder, str, ku9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new etc(cn.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        ku9Var.k(spannableStringBuilder, 0, ku9Var.g0);
        ku9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new ku9(i, h8cVar, context);
    }
}
