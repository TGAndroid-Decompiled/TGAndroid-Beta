package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class ss9 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ts9 ts9Var = (ts9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) zqcVar.H;
        int i = zqcVar.A;
        String str = (String) zqcVar.m;
        boolean z2 = zqcVar.e;
        ei9 ei9Var = ts9Var.c;
        rs9 rs9Var = ts9Var.g0;
        if (rs9Var == null || ts9Var.f0 != stargiftattributemodel.document.id) {
            ts9Var.f0 = stargiftattributemodel.document.id;
            if (rs9Var != null) {
                rs9Var.o(ei9Var);
            }
            ts9Var.g0 = new rm(3, ts9Var.e0, stargiftattributemodel.document);
        }
        if (ei9Var.isAttachedToWindow()) {
            ts9Var.g0.b(ei9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = cm.x1(spannableStringBuilder, str, ts9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new wqc(cm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        ts9Var.k(spannableStringBuilder, 0, ts9Var.g0);
        ts9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new ts9(i, f6cVar, context);
    }
}
