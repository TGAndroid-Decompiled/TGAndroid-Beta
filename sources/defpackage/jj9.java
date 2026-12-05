package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class jj9 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ij9 ij9Var;
        kj9 kj9Var = (kj9) view;
        TL_stars.StarGift starGift = (TL_stars.StarGift) rfcVar.H;
        String str = (String) rfcVar.m;
        boolean z2 = rfcVar.e;
        x89 x89Var = kj9Var.c;
        TLRPC.Document document = starGift.getDocument();
        if (document != null && ((ij9Var = kj9Var.b0) == null || kj9Var.a0 != document.id)) {
            kj9Var.a0 = document.id;
            if (ij9Var != null) {
                ij9Var.o(x89Var);
            }
            kj9Var.b0 = new em(3, kj9Var.W, document);
        }
        if (kj9Var.b0 != null && x89Var.isAttachedToWindow()) {
            kj9Var.b0.b(x89Var);
        }
        CharSequence charSequence = starGift.title;
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.isEmpty(str)) {
            charSequence = pl.w1(charSequence, str, kj9Var.P);
        }
        SpannableStringBuilder spannableStringBuilder = charSequence;
        if (starGift.availability_resale > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) ag6.E(starGift.availability_resale, ','));
            spannableStringBuilder2.setSpan(new ofc(pl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        kj9Var.j(spannableStringBuilder, 0, kj9Var.b0);
        kj9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new kj9(i, hvbVar, context);
    }
}
