package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class uj9 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        tj9 tj9Var;
        vj9 vj9Var = (vj9) view;
        TL_stars.StarGift starGift = (TL_stars.StarGift) yfcVar.H;
        String str = (String) yfcVar.m;
        boolean z2 = yfcVar.e;
        g99 g99Var = vj9Var.c;
        TLRPC.Document document = starGift.getDocument();
        if (document != null && ((tj9Var = vj9Var.d0) == null || vj9Var.c0 != document.id)) {
            vj9Var.c0 = document.id;
            if (tj9Var != null) {
                tj9Var.o(g99Var);
            }
            vj9Var.d0 = new jm(3, vj9Var.b0, document);
        }
        if (vj9Var.d0 != null && g99Var.isAttachedToWindow()) {
            vj9Var.d0.b(g99Var);
        }
        CharSequence charSequence = starGift.title;
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.isEmpty(str)) {
            charSequence = ul.w1(charSequence, str, vj9Var.P);
        }
        SpannableStringBuilder spannableStringBuilder = charSequence;
        if (starGift.availability_resale > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) fg6.E(starGift.availability_resale, ','));
            spannableStringBuilder2.setSpan(new vfc(ul.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        vj9Var.k(spannableStringBuilder, 0, vj9Var.d0);
        vj9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new vj9(i, nvbVar, context);
    }
}
