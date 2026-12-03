package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class s4b extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    public static cec i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        String e;
        cec L = cec.L(s4b.class);
        L.d = i;
        L.A = i2;
        long j = tL_starsTopupOption.stars;
        L.C = j;
        L.m = qf6.H(' ', "StarsCount", (int) j);
        if (tL_starsTopupOption.loadingStorePrice) {
            e = null;
        } else {
            e = bj0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        }
        L.n = e;
        L.H = tL_starsTopupOption;
        return L;
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        float f;
        t4b t4bVar = (t4b) view;
        int i = cecVar.A;
        CharSequence charSequence = cecVar.m;
        CharSequence charSequence2 = cecVar.n;
        vn vnVar = t4bVar.e;
        TextView textView = t4bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        t4bVar.n = i;
        if (!equals) {
            t4bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (t4bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                t4bVar.f = spannableString;
                spannableString.setSpan(new ze6(pl.M(55.0f), vnVar), 0, t4bVar.f.length(), 33);
            }
            charSequence2 = t4bVar.f;
        }
        vnVar.setText(charSequence2);
        if (qf6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (equals) {
            textView.animate().translationX(f * (i - 1) * pl.M(2.66f)).setDuration(320L).setInterpolator(k63.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * pl.M(2.66f));
        }
        t4bVar.h = z;
        t4bVar.invalidate();
    }

    @Override
    public final boolean c(cec cecVar, cec cecVar2) {
        if (cecVar.A == cecVar2.A && cecVar.d == cecVar2.d && TextUtils.equals(cecVar.n, cecVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new t4b(context, stbVar);
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        if (cecVar.d == cecVar2.d) {
            return true;
        }
        return false;
    }
}
