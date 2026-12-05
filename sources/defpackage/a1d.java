package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class a1d extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        float f;
        float f2;
        b1d b1dVar = (b1d) view;
        String charSequence = rfcVar.m.toString();
        long j = rfcVar.C;
        int i = rfcVar.A;
        boolean z2 = rfcVar.r;
        TextView textView = b1dVar.c;
        TextView textView2 = b1dVar.b;
        textView2.setText(w0d.a0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) ag6.M0(2131748522, null));
            spannableStringBuilder.setSpan(new jf6(pl.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.w(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(ag6.V(null, null, 2131742622, spannableStringBuilder, ag6.Q(i)));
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
        ImageView imageView = b1dVar.d;
        if (z2) {
            f3 = 0.5f;
        }
        imageView.setAlpha(f3);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new b1d(context, hvbVar);
    }
}
