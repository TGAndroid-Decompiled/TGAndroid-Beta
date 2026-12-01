package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class nh9 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        mh9 mh9Var;
        oh9 oh9Var = (oh9) view;
        TL_stars.StarGift starGift = (TL_stars.StarGift) hdcVar.H;
        String str = (String) hdcVar.m;
        boolean z2 = hdcVar.e;
        w69 w69Var = oh9Var.c;
        TLRPC.Document document = starGift.getDocument();
        if (document != null && ((mh9Var = oh9Var.b0) == null || oh9Var.a0 != document.id)) {
            oh9Var.a0 = document.id;
            if (mh9Var != null) {
                mh9Var.o(w69Var);
            }
            oh9Var.b0 = new vl(3, oh9Var.W, document);
        }
        if (oh9Var.b0 != null && w69Var.isAttachedToWindow()) {
            oh9Var.b0.b(w69Var);
        }
        CharSequence charSequence = starGift.title;
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.isEmpty(str)) {
            charSequence = gl.v1(charSequence, str, oh9Var.P);
        }
        SpannableStringBuilder spannableStringBuilder = charSequence;
        if (starGift.availability_resale > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) ue6.E(starGift.availability_resale, ','));
            spannableStringBuilder2.setSpan(new edc(gl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        oh9Var.j(spannableStringBuilder, 0, oh9Var.b0);
        oh9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new oh9(i, atbVar, context);
    }
}
