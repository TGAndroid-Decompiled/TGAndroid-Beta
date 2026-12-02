package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class qyc extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        float f;
        float f2;
        ryc rycVar = (ryc) view;
        String charSequence = hdcVar.m.toString();
        long j = hdcVar.C;
        int i = hdcVar.A;
        boolean z2 = hdcVar.r;
        TextView textView = rycVar.c;
        TextView textView2 = rycVar.b;
        textView2.setText(myc.a0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) ue6.M0(2131748522, null));
            spannableStringBuilder.setSpan(new de6(gl.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.w(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(ue6.V(null, null, 2131742668, spannableStringBuilder, ue6.Q(i)));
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
        ImageView imageView = rycVar.d;
        if (z2) {
            f3 = 0.5f;
        }
        imageView.setAlpha(f3);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new ryc(context, atbVar);
    }
}
