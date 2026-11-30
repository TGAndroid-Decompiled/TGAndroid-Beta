package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class jg9 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ig9 ig9Var;
        kg9 kg9Var = (kg9) view;
        TL_stars.StarGift starGift = (TL_stars.StarGift) accVar.H;
        String str = (String) accVar.m;
        boolean z2 = accVar.e;
        s59 s59Var = kg9Var.c;
        TLRPC.Document document = starGift.getDocument();
        if (document != null && ((ig9Var = kg9Var.b0) == null || kg9Var.a0 != document.id)) {
            kg9Var.a0 = document.id;
            if (ig9Var != null) {
                ig9Var.o(s59Var);
            }
            kg9Var.b0 = new wl(3, kg9Var.W, document);
        }
        if (kg9Var.b0 != null && s59Var.isAttachedToWindow()) {
            kg9Var.b0.b(s59Var);
        }
        CharSequence charSequence = starGift.title;
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.isEmpty(str)) {
            charSequence = hl.v1(charSequence, str, kg9Var.P);
        }
        SpannableStringBuilder spannableStringBuilder = charSequence;
        if (starGift.availability_resale > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) xd6.E(starGift.availability_resale, ','));
            spannableStringBuilder2.setSpan(new xbc(hl.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        kg9Var.j(spannableStringBuilder, 0, kg9Var.b0);
        kg9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new kg9(i, trbVar, context);
    }
}
