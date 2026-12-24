package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class ugd extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        float f;
        float f2;
        vgd vgdVar = (vgd) view;
        String charSequence = htcVar.m.toString();
        long j = htcVar.C;
        int i = htcVar.A;
        boolean z2 = htcVar.r;
        TextView textView = vgdVar.c;
        TextView textView2 = vgdVar.b;
        textView2.setText(pgd.h0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) xo6.M0(2131748415, null));
            spannableStringBuilder.setSpan(new go6(cn.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.y(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(xo6.V(null, null, 2131742470, spannableStringBuilder, xo6.Q(i)));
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
        ImageView imageView = vgdVar.d;
        if (z2) {
            f3 = 0.5f;
        }
        imageView.setAlpha(f3);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new vgd(context, h8cVar);
    }
}
