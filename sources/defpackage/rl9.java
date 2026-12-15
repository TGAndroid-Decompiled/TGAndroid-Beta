package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class rl9 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        sl9 sl9Var = (sl9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) zhcVar.H;
        int i = zhcVar.A;
        String str = (String) zhcVar.m;
        boolean z2 = zhcVar.e;
        rxb rxbVar = sl9Var.P;
        db9 db9Var = sl9Var.c;
        ql9 ql9Var = sl9Var.d0;
        if (ql9Var == null || sl9Var.c0 != stargiftattributepattern.document.id) {
            sl9Var.c0 = stargiftattributepattern.document.id;
            if (ql9Var != null) {
                ql9Var.o(db9Var);
            }
            ?? qmVar = new qm(3, sl9Var.b0, stargiftattributepattern.document);
            sl9Var.d0 = qmVar;
            xyb.x(sl9Var, qmVar, vxb.y8, rxbVar, PorterDuff.Mode.SRC_IN);
        }
        if (db9Var.isAttachedToWindow()) {
            sl9Var.d0.b(db9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = bm.x1(spannableStringBuilder, str, rxbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new whc(bm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        sl9Var.k(spannableStringBuilder, 0, sl9Var.d0);
        sl9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new sl9(i, rxbVar, context);
    }
}
