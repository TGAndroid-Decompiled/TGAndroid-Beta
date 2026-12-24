package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class f7d extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        float f;
        float f2;
        g7d g7dVar = (g7d) view;
        String charSequence = ykcVar.m.toString();
        long j = ykcVar.C;
        int i = ykcVar.A;
        boolean z2 = ykcVar.r;
        TextView textView = g7dVar.c;
        TextView textView2 = g7dVar.b;
        textView2.setText(b7d.a0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) wi6.M0(2131748448, null));
            spannableStringBuilder.setSpan(new fi6(bm.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.y(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(wi6.V(null, null, 2131742501, spannableStringBuilder, wi6.Q(i)));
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
        ImageView imageView = g7dVar.d;
        if (z2) {
            f3 = 0.5f;
        }
        imageView.setAlpha(f3);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new g7d(context, k0cVar);
    }
}
