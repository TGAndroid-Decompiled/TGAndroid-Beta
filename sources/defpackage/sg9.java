package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class sg9 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        tg9 tg9Var = (tg9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) accVar.H;
        int i = accVar.A;
        String str = (String) accVar.m;
        boolean z2 = accVar.e;
        trb trbVar = tg9Var.P;
        s59 s59Var = tg9Var.c;
        rg9 rg9Var = tg9Var.b0;
        if (rg9Var == null || tg9Var.a0 != stargiftattributepattern.document.id) {
            tg9Var.a0 = stargiftattributepattern.document.id;
            if (rg9Var != null) {
                rg9Var.o(s59Var);
            }
            ?? wlVar = new wl(3, tg9Var.W, stargiftattributepattern.document);
            tg9Var.b0 = wlVar;
            vsb.x(tg9Var, wlVar, xrb.E8, trbVar, PorterDuff.Mode.SRC_IN);
        }
        if (s59Var.isAttachedToWindow()) {
            tg9Var.b0.b(s59Var);
        }
        SpannableStringBuilder spannableStringBuilder = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = hl.v1(spannableStringBuilder, str, trbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new xbc(hl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        tg9Var.j(spannableStringBuilder, 0, tg9Var.b0);
        tg9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new tg9(i, trbVar, context);
    }
}
