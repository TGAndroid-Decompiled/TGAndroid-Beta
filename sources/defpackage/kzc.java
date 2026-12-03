package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class kzc extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        float f;
        float f2;
        lzc lzcVar = (lzc) view;
        String charSequence = becVar.m.toString();
        long j = becVar.C;
        int i = becVar.A;
        boolean z2 = becVar.r;
        TextView textView = lzcVar.c;
        TextView textView2 = lzcVar.b;
        textView2.setText(gzc.a0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) of6.M0(2131748522, null));
            spannableStringBuilder.setSpan(new xe6(ol.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.w(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(of6.V(null, null, 2131742667, spannableStringBuilder, of6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        float f3 = 1.0f;
        if (z2) {
            f = 0.5f;
        } else {
            f = 1.0f;
        }
        textView2.setAlpha(f);
        if (z2) {
            f2 = 0.5f;
        } else {
            f2 = 1.0f;
        }
        textView.setAlpha(f2);
        ImageView imageView = lzcVar.d;
        if (z2) {
            f3 = 0.5f;
        }
        imageView.setAlpha(f3);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new lzc(context, rtbVar);
    }
}
