package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class u1b extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    public static ebc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        String e;
        ebc K = ebc.K(u1b.class);
        K.d = i;
        K.A = i2;
        long j = tL_starsTopupOption.stars;
        K.C = j;
        K.m = nd6.H(' ', "StarsCount", (int) j);
        if (tL_starsTopupOption.loadingStorePrice) {
            e = null;
        } else {
            e = dj0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        }
        K.n = e;
        K.H = tL_starsTopupOption;
        return K;
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        float f;
        v1b v1bVar = (v1b) view;
        int i = ebcVar.A;
        CharSequence charSequence = ebcVar.m;
        CharSequence charSequence2 = ebcVar.n;
        jo joVar = v1bVar.e;
        TextView textView = v1bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        v1bVar.n = i;
        if (!equals) {
            v1bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (v1bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                v1bVar.f = spannableString;
                spannableString.setSpan(new xc6(hm.L(55.0f), joVar), 0, v1bVar.f.length(), 33);
            }
            charSequence2 = v1bVar.f;
        }
        joVar.setText(charSequence2);
        if (nd6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (equals) {
            textView.animate().translationX(f * (i - 1) * hm.L(2.66f)).setDuration(320L).setInterpolator(r53.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * hm.L(2.66f));
        }
        v1bVar.h = z;
        v1bVar.invalidate();
    }

    @Override
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.A == ebcVar2.A && ebcVar.d == ebcVar2.d && TextUtils.equals(ebcVar.n, ebcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new v1b(context, wqbVar);
    }

    @Override
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.d == ebcVar2.d) {
            return true;
        }
        return false;
    }
}
