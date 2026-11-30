package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class cf9 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        bf9 bf9Var;
        df9 df9Var = (df9) view;
        TL_stars.StarGift starGift = (TL_stars.StarGift) tacVar.H;
        String str = (String) tacVar.m;
        boolean z2 = tacVar.e;
        m49 m49Var = df9Var.c;
        TLRPC.Document document = starGift.getDocument();
        if (document != null && ((bf9Var = df9Var.b0) == null || df9Var.a0 != document.id)) {
            df9Var.a0 = document.id;
            if (bf9Var != null) {
                bf9Var.o(m49Var);
            }
            df9Var.b0 = new vl(3, df9Var.W, document);
        }
        if (df9Var.b0 != null && m49Var.isAttachedToWindow()) {
            df9Var.b0.b(m49Var);
        }
        CharSequence charSequence = starGift.title;
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.isEmpty(str)) {
            charSequence = gl.v1(charSequence, str, df9Var.P);
        }
        SpannableStringBuilder spannableStringBuilder = charSequence;
        if (starGift.availability_resale > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) sc6.E(starGift.availability_resale, ','));
            spannableStringBuilder2.setSpan(new qac(gl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        df9Var.j(spannableStringBuilder, 0, df9Var.b0);
        df9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new df9(i, kqbVar, context);
    }
}
