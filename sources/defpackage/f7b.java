package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class f7b extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    public static ggc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        String e;
        ggc L = ggc.L(f7b.class);
        L.d = i;
        L.A = i2;
        long j = tL_starsTopupOption.stars;
        L.C = j;
        L.m = jh6.H(' ', "StarsCount", (int) j);
        if (tL_starsTopupOption.loadingStorePrice) {
            e = null;
        } else {
            e = mj0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        }
        L.n = e;
        L.H = tL_starsTopupOption;
        return L;
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        float f;
        g7b g7bVar = (g7b) view;
        int i = ggcVar.A;
        CharSequence charSequence = ggcVar.m;
        CharSequence charSequence2 = ggcVar.n;
        io ioVar = g7bVar.e;
        TextView textView = g7bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        g7bVar.n = i;
        if (!equals) {
            g7bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (g7bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                g7bVar.f = spannableString;
                spannableString.setSpan(new sg6(am.M(55.0f), ioVar), 0, g7bVar.f.length(), 33);
            }
            charSequence2 = g7bVar.f;
        }
        ioVar.setText(charSequence2);
        if (jh6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (equals) {
            textView.animate().translationX(f * (i - 1) * am.M(2.66f)).setDuration(320L).setInterpolator(r63.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * am.M(2.66f));
        }
        g7bVar.h = z;
        g7bVar.invalidate();
    }

    @Override
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.A == ggcVar2.A && ggcVar.d == ggcVar2.d && TextUtils.equals(ggcVar.n, ggcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new g7b(context, ewbVar);
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.d == ggcVar2.d) {
            return true;
        }
        return false;
    }
}
