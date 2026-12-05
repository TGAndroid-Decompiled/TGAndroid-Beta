package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class e6b extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    public static rfc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        String e;
        rfc L = rfc.L(e6b.class);
        L.d = i;
        L.A = i2;
        long j = tL_starsTopupOption.stars;
        L.C = j;
        L.m = ag6.H(' ', "StarsCount", (int) j);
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
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        float f;
        f6b f6bVar = (f6b) view;
        int i = rfcVar.A;
        CharSequence charSequence = rfcVar.m;
        CharSequence charSequence2 = rfcVar.n;
        vn vnVar = f6bVar.e;
        TextView textView = f6bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        f6bVar.n = i;
        if (!equals) {
            f6bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (f6bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                f6bVar.f = spannableString;
                spannableString.setSpan(new jf6(pl.M(55.0f), vnVar), 0, f6bVar.f.length(), 33);
            }
            charSequence2 = f6bVar.f;
        }
        vnVar.setText(charSequence2);
        if (ag6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (equals) {
            textView.animate().translationX(f * (i - 1) * pl.M(2.66f)).setDuration(320L).setInterpolator(j63.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * pl.M(2.66f));
        }
        f6bVar.h = z;
        f6bVar.invalidate();
    }

    @Override
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.A == rfcVar2.A && rfcVar.d == rfcVar2.d && TextUtils.equals(rfcVar.n, rfcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new f6b(context, hvbVar);
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.d == rfcVar2.d) {
            return true;
        }
        return false;
    }
}
