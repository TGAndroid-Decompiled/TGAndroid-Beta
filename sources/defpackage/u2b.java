package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class u2b extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    public static acc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        String e;
        acc K = acc.K(u2b.class);
        K.d = i;
        K.A = i2;
        long j = tL_starsTopupOption.stars;
        K.C = j;
        K.m = xd6.H(' ', "StarsCount", (int) j);
        if (tL_starsTopupOption.loadingStorePrice) {
            e = null;
        } else {
            e = di0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        }
        K.n = e;
        K.H = tL_starsTopupOption;
        return K;
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        float f;
        v2b v2bVar = (v2b) view;
        int i = accVar.A;
        CharSequence charSequence = accVar.m;
        CharSequence charSequence2 = accVar.n;
        in inVar = v2bVar.e;
        TextView textView = v2bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        v2bVar.n = i;
        if (!equals) {
            v2bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (v2bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                v2bVar.f = spannableString;
                spannableString.setSpan(new gd6(hl.M(55.0f), inVar), 0, v2bVar.f.length(), 33);
            }
            charSequence2 = v2bVar.f;
        }
        inVar.setText(charSequence2);
        if (xd6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (equals) {
            textView.animate().translationX(f * (i - 1) * hl.M(2.66f)).setDuration(320L).setInterpolator(v43.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * hl.M(2.66f));
        }
        v2bVar.h = z;
        v2bVar.invalidate();
    }

    @Override
    public final boolean c(acc accVar, acc accVar2) {
        if (accVar.A == accVar2.A && accVar.d == accVar2.d && TextUtils.equals(accVar.n, accVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new v2b(context, trbVar);
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        if (accVar.d == accVar2.d) {
            return true;
        }
        return false;
    }
}
