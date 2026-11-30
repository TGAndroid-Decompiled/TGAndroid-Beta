package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class lf9 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        mf9 mf9Var = (mf9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) tacVar.H;
        int i = tacVar.A;
        String str = (String) tacVar.m;
        boolean z2 = tacVar.e;
        kqb kqbVar = mf9Var.P;
        m49 m49Var = mf9Var.c;
        kf9 kf9Var = mf9Var.b0;
        if (kf9Var == null || mf9Var.a0 != stargiftattributepattern.document.id) {
            mf9Var.a0 = stargiftattributepattern.document.id;
            if (kf9Var != null) {
                kf9Var.o(m49Var);
            }
            ?? vlVar = new vl(3, mf9Var.W, stargiftattributepattern.document);
            mf9Var.b0 = vlVar;
            nrb.x(mf9Var, vlVar, pqb.E8, kqbVar, PorterDuff.Mode.SRC_IN);
        }
        if (m49Var.isAttachedToWindow()) {
            mf9Var.b0.b(m49Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = gl.v1(spannableStringBuilder, str, kqbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new qac(gl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        mf9Var.j(spannableStringBuilder, 0, mf9Var.b0);
        mf9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new mf9(i, kqbVar, context);
    }
}
