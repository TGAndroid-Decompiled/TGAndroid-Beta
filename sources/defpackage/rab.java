package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class rab extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    public static ykc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        String e;
        ykc M = ykc.M(rab.class);
        M.d = i;
        M.A = i2;
        long j = tL_starsTopupOption.stars;
        M.C = j;
        M.m = wi6.H(' ', "StarsCount", (int) j);
        if (tL_starsTopupOption.loadingStorePrice) {
            e = null;
        } else {
            e = mj0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        }
        M.n = e;
        M.H = tL_starsTopupOption;
        return M;
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        float f;
        sab sabVar = (sab) view;
        int i = ykcVar.A;
        CharSequence charSequence = ykcVar.m;
        CharSequence charSequence2 = ykcVar.n;
        jo joVar = sabVar.e;
        TextView textView = sabVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        sabVar.n = i;
        if (!equals) {
            sabVar.r.f(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (sabVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                sabVar.f = spannableString;
                spannableString.setSpan(new fi6(bm.M(55.0f), joVar), 0, sabVar.f.length(), 33);
            }
            charSequence2 = sabVar.f;
        }
        joVar.setText(charSequence2);
        if (wi6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (equals) {
            textView.animate().translationX(f * (i - 1) * bm.M(2.66f)).setDuration(320L).setInterpolator(a73.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * bm.M(2.66f));
        }
        sabVar.h = z;
        sabVar.invalidate();
    }

    @Override
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.A == ykcVar2.A && ykcVar.d == ykcVar2.d && TextUtils.equals(ykcVar.n, ykcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new sab(context, k0cVar);
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.d == ykcVar2.d) {
            return true;
        }
        return false;
    }
}
