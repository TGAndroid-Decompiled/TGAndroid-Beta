package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class ol9 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        pl9 pl9Var = (pl9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) zhcVar.H;
        int i = zhcVar.A;
        String str = (String) zhcVar.m;
        boolean z2 = zhcVar.e;
        db9 db9Var = pl9Var.c;
        nl9 nl9Var = pl9Var.d0;
        if (nl9Var == null || pl9Var.c0 != stargiftattributemodel.document.id) {
            pl9Var.c0 = stargiftattributemodel.document.id;
            if (nl9Var != null) {
                nl9Var.o(db9Var);
            }
            pl9Var.d0 = new qm(3, pl9Var.b0, stargiftattributemodel.document);
        }
        if (db9Var.isAttachedToWindow()) {
            pl9Var.d0.b(db9Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = bm.x1(spannableStringBuilder, str, pl9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new whc(bm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        pl9Var.k(spannableStringBuilder, 0, pl9Var.d0);
        pl9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new pl9(i, rxbVar, context);
    }
}
