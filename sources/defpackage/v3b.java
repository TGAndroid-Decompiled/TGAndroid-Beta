package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class v3b extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    public static cdc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        String e;
        cdc K = cdc.K(v3b.class);
        K.d = i;
        K.A = i2;
        long j = tL_starsTopupOption.stars;
        K.C = j;
        K.m = ue6.H(' ', "StarsCount", (int) j);
        if (tL_starsTopupOption.loadingStorePrice) {
            e = null;
        } else {
            e = ni0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        }
        K.n = e;
        K.H = tL_starsTopupOption;
        return K;
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        float f;
        w3b w3bVar = (w3b) view;
        int i = cdcVar.A;
        CharSequence charSequence = cdcVar.m;
        CharSequence charSequence2 = cdcVar.n;
        hn hnVar = w3bVar.e;
        TextView textView = w3bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        w3bVar.n = i;
        if (!equals) {
            w3bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (w3bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                w3bVar.f = spannableString;
                spannableString.setSpan(new de6(gl.M(55.0f), hnVar), 0, w3bVar.f.length(), 33);
            }
            charSequence2 = w3bVar.f;
        }
        hnVar.setText(charSequence2);
        if (ue6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (equals) {
            textView.animate().translationX(f * (i - 1) * gl.M(2.66f)).setDuration(320L).setInterpolator(q53.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * gl.M(2.66f));
        }
        w3bVar.h = z;
        w3bVar.invalidate();
    }

    @Override
    public final boolean c(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.A == cdcVar2.A && cdcVar.d == cdcVar2.d && TextUtils.equals(cdcVar.n, cdcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new w3b(context, vsbVar);
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.d == cdcVar2.d) {
            return true;
        }
        return false;
    }
}
