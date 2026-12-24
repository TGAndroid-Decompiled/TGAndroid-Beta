package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class oib extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    public static htc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        String e;
        htc M = htc.M(oib.class);
        M.d = i;
        M.A = i2;
        long j = tL_starsTopupOption.stars;
        M.C = j;
        M.m = xo6.H(' ', "StarsCount", (int) j);
        if (tL_starsTopupOption.loadingStorePrice) {
            e = null;
        } else {
            e = yk0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        }
        M.n = e;
        M.H = tL_starsTopupOption;
        return M;
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        float f;
        pib pibVar = (pib) view;
        int i = htcVar.A;
        CharSequence charSequence = htcVar.m;
        CharSequence charSequence2 = htcVar.n;
        kp kpVar = pibVar.e;
        TextView textView = pibVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        pibVar.n = i;
        if (!equals) {
            pibVar.r.f(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (pibVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                pibVar.f = spannableString;
                spannableString.setSpan(new go6(cn.M(55.0f), kpVar), 0, pibVar.f.length(), 33);
            }
            charSequence2 = pibVar.f;
        }
        kpVar.setText(charSequence2);
        if (xo6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (equals) {
            textView.animate().translationX(f * (i - 1) * cn.M(2.66f)).setDuration(320L).setInterpolator(m93.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * cn.M(2.66f));
        }
        pibVar.h = z;
        pibVar.invalidate();
    }

    @Override
    public final boolean c(htc htcVar, htc htcVar2) {
        if (htcVar.A == htcVar2.A && htcVar.d == htcVar2.d && TextUtils.equals(htcVar.n, htcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new pib(context, h8cVar);
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        if (htcVar.d == htcVar2.d) {
            return true;
        }
        return false;
    }
}
