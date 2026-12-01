package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class kh9 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        jh9 jh9Var;
        lh9 lh9Var = (lh9) view;
        TL_stars.StarGift starGift = (TL_stars.StarGift) cdcVar.H;
        String str = (String) cdcVar.m;
        boolean z2 = cdcVar.e;
        r69 r69Var = lh9Var.c;
        TLRPC.Document document = starGift.getDocument();
        if (document != null && ((jh9Var = lh9Var.b0) == null || lh9Var.a0 != document.id)) {
            lh9Var.a0 = document.id;
            if (jh9Var != null) {
                jh9Var.o(r69Var);
            }
            lh9Var.b0 = new vl(3, lh9Var.W, document);
        }
        if (lh9Var.b0 != null && r69Var.isAttachedToWindow()) {
            lh9Var.b0.b(r69Var);
        }
        CharSequence charSequence = starGift.title;
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.isEmpty(str)) {
            charSequence = gl.v1(charSequence, str, lh9Var.P);
        }
        SpannableStringBuilder spannableStringBuilder = charSequence;
        if (starGift.availability_resale > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) ue6.E(starGift.availability_resale, ','));
            spannableStringBuilder2.setSpan(new zcc(gl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        lh9Var.j(spannableStringBuilder, 0, lh9Var.b0);
        lh9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new lh9(i, vsbVar, context);
    }
}
