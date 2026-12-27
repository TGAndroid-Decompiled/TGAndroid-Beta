package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class iib extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    public static lce i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        String e;
        lce M = lce.M(iib.class);
        M.d = i;
        M.A = i2;
        long j = tL_starsTopupOption.stars;
        M.C = j;
        M.m = qo6.H(' ', "StarsCount", (int) j);
        if (tL_starsTopupOption.loadingStorePrice) {
            e = null;
        } else {
            e = vk0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        }
        M.n = e;
        M.H = tL_starsTopupOption;
        return M;
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        float f;
        jib jibVar = (jib) view;
        int i = lceVar.A;
        CharSequence charSequence = lceVar.m;
        CharSequence charSequence2 = lceVar.n;
        ip ipVar = jibVar.e;
        TextView textView = jibVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        jibVar.n = i;
        if (!equals) {
            jibVar.r.f(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (jibVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                jibVar.f = spannableString;
                spannableString.setSpan(new zn6(an.M(55.0f), ipVar), 0, jibVar.f.length(), 33);
            }
            charSequence2 = jibVar.f;
        }
        ipVar.setText(charSequence2);
        if (qo6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (equals) {
            textView.animate().translationX(f * (i - 1) * an.M(2.66f)).setDuration(320L).setInterpolator(d93.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * an.M(2.66f));
        }
        jibVar.h = z;
        jibVar.invalidate();
    }

    @Override
    public final boolean c(lce lceVar, lce lceVar2) {
        if (lceVar.A == lceVar2.A && lceVar.d == lceVar2.d && TextUtils.equals(lceVar.n, lceVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new jib(context, krdVar);
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        if (lceVar.d == lceVar2.d) {
            return true;
        }
        return false;
    }
}
