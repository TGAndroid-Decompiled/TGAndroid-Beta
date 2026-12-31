package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class h2g extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        float f;
        float f2;
        i2g i2gVar = (i2g) view;
        String charSequence = affVar.m.toString();
        long j = affVar.C;
        int i = affVar.A;
        boolean z2 = affVar.r;
        TextView textView = i2gVar.c;
        TextView textView2 = i2gVar.b;
        textView2.setText(c2g.f0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) rf6.M0(2131748415, null));
            spannableStringBuilder.setSpan(new je6(pm.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.y(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(rf6.V(null, null, 2131742436, spannableStringBuilder, rf6.Q(i)));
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
        ImageView imageView = i2gVar.d;
        if (z2) {
            f3 = 0.5f;
        }
        imageView.setAlpha(f3);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new i2g(context, wueVar);
    }
}
