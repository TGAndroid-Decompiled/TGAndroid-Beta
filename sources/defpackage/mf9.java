package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class mf9 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        lf9 lf9Var;
        nf9 nf9Var = (nf9) view;
        TL_stars.StarGift starGift = (TL_stars.StarGift) ebcVar.H;
        String str = (String) ebcVar.m;
        boolean z2 = ebcVar.e;
        t49 t49Var = nf9Var.c;
        TLRPC.Document document = starGift.getDocument();
        if (document != null && ((lf9Var = nf9Var.b0) == null || nf9Var.a0 != document.id)) {
            nf9Var.a0 = document.id;
            if (lf9Var != null) {
                lf9Var.o(t49Var);
            }
            nf9Var.b0 = new wm(3, nf9Var.W, document);
        }
        if (nf9Var.b0 != null && t49Var.isAttachedToWindow()) {
            nf9Var.b0.b(t49Var);
        }
        CharSequence charSequence = starGift.title;
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.isEmpty(str)) {
            charSequence = hm.u1(charSequence, str, nf9Var.P);
        }
        SpannableStringBuilder spannableStringBuilder = charSequence;
        if (starGift.availability_resale > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) nd6.E(starGift.availability_resale, ','));
            spannableStringBuilder2.setSpan(new bbc(hm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        nf9Var.j(spannableStringBuilder, 0, nf9Var.b0);
        nf9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new nf9(i, wqbVar, context);
    }
}
