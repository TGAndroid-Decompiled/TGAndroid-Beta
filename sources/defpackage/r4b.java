package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class r4b extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    public static bec i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        String e;
        bec L = bec.L(r4b.class);
        L.d = i;
        L.A = i2;
        long j = tL_starsTopupOption.stars;
        L.C = j;
        L.m = of6.H(' ', "StarsCount", (int) j);
        if (tL_starsTopupOption.loadingStorePrice) {
            e = null;
        } else {
            e = aj0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        }
        L.n = e;
        L.H = tL_starsTopupOption;
        return L;
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        float f;
        s4b s4bVar = (s4b) view;
        int i = becVar.A;
        CharSequence charSequence = becVar.m;
        CharSequence charSequence2 = becVar.n;
        un unVar = s4bVar.e;
        TextView textView = s4bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        s4bVar.n = i;
        if (!equals) {
            s4bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (s4bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                s4bVar.f = spannableString;
                spannableString.setSpan(new xe6(ol.M(55.0f), unVar), 0, s4bVar.f.length(), 33);
            }
            charSequence2 = s4bVar.f;
        }
        unVar.setText(charSequence2);
        if (of6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (equals) {
            textView.animate().translationX(f * (i - 1) * ol.M(2.66f)).setDuration(320L).setInterpolator(j63.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * ol.M(2.66f));
        }
        s4bVar.h = z;
        s4bVar.invalidate();
    }

    @Override
    public final boolean c(bec becVar, bec becVar2) {
        if (becVar.A == becVar2.A && becVar.d == becVar2.d && TextUtils.equals(becVar.n, becVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new s4b(context, rtbVar);
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        if (becVar.d == becVar2.d) {
            return true;
        }
        return false;
    }
}
