package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class pg9 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        qg9 qg9Var = (qg9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) accVar.H;
        int i = accVar.A;
        String str = (String) accVar.m;
        boolean z2 = accVar.e;
        s59 s59Var = qg9Var.c;
        og9 og9Var = qg9Var.b0;
        if (og9Var == null || qg9Var.a0 != stargiftattributemodel.document.id) {
            qg9Var.a0 = stargiftattributemodel.document.id;
            if (og9Var != null) {
                og9Var.o(s59Var);
            }
            qg9Var.b0 = new wl(3, qg9Var.W, stargiftattributemodel.document);
        }
        if (s59Var.isAttachedToWindow()) {
            qg9Var.b0.b(s59Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = hl.v1(spannableStringBuilder, str, qg9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new xbc(hl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        qg9Var.j(spannableStringBuilder, 0, qg9Var.b0);
        qg9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new qg9(i, trbVar, context);
    }
}
