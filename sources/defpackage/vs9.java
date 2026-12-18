package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class vs9 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ws9 ws9Var = (ws9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) zqcVar.H;
        int i = zqcVar.A;
        String str = (String) zqcVar.m;
        boolean z2 = zqcVar.e;
        f6c f6cVar = ws9Var.S;
        ei9 ei9Var = ws9Var.c;
        us9 us9Var = ws9Var.g0;
        if (us9Var == null || ws9Var.f0 != stargiftattributepattern.document.id) {
            ws9Var.f0 = stargiftattributepattern.document.id;
            if (us9Var != null) {
                us9Var.o(ei9Var);
            }
            ?? rmVar = new rm(3, ws9Var.e0, stargiftattributepattern.document);
            ws9Var.g0 = rmVar;
            m7c.x(ws9Var, rmVar, j6c.y8, f6cVar, PorterDuff.Mode.SRC_IN);
        }
        if (ei9Var.isAttachedToWindow()) {
            ws9Var.g0.b(ei9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = cm.x1(spannableStringBuilder, str, f6cVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new wqc(cm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        ws9Var.k(spannableStringBuilder, 0, ws9Var.g0);
        ws9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new ws9(i, f6cVar, context);
    }
}
