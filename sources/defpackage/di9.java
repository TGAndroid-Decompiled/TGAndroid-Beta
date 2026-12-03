package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class di9 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ci9 ci9Var;
        ei9 ei9Var = (ei9) view;
        TL_stars.StarGift starGift = (TL_stars.StarGift) cecVar.H;
        String str = (String) cecVar.m;
        boolean z2 = cecVar.e;
        o79 o79Var = ei9Var.c;
        TLRPC.Document document = starGift.getDocument();
        if (document != null && ((ci9Var = ei9Var.b0) == null || ei9Var.a0 != document.id)) {
            ei9Var.a0 = document.id;
            if (ci9Var != null) {
                ci9Var.o(o79Var);
            }
            ei9Var.b0 = new em(3, ei9Var.W, document);
        }
        if (ei9Var.b0 != null && o79Var.isAttachedToWindow()) {
            ei9Var.b0.b(o79Var);
        }
        CharSequence charSequence = starGift.title;
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.isEmpty(str)) {
            charSequence = pl.w1(charSequence, str, ei9Var.P);
        }
        SpannableStringBuilder spannableStringBuilder = charSequence;
        if (starGift.availability_resale > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) qf6.E(starGift.availability_resale, ','));
            spannableStringBuilder2.setSpan(new zdc(pl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        ei9Var.j(spannableStringBuilder, 0, ei9Var.b0);
        ei9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new ei9(i, stbVar, context);
    }
}
