package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class r8b extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    public static zhc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        String e;
        zhc M = zhc.M(r8b.class);
        M.d = i;
        M.A = i2;
        long j = tL_starsTopupOption.stars;
        M.C = j;
        M.m = fi6.H(' ', "StarsCount", (int) j);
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
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        float f;
        s8b s8bVar = (s8b) view;
        int i = zhcVar.A;
        CharSequence charSequence = zhcVar.m;
        CharSequence charSequence2 = zhcVar.n;
        jo joVar = s8bVar.e;
        TextView textView = s8bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        s8bVar.n = i;
        if (!equals) {
            s8bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (s8bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                s8bVar.f = spannableString;
                spannableString.setSpan(new oh6(bm.M(55.0f), joVar), 0, s8bVar.f.length(), 33);
            }
            charSequence2 = s8bVar.f;
        }
        joVar.setText(charSequence2);
        if (fi6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (equals) {
            textView.animate().translationX(f * (i - 1) * bm.M(2.66f)).setDuration(320L).setInterpolator(f73.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * bm.M(2.66f));
        }
        s8bVar.h = z;
        s8bVar.invalidate();
    }

    @Override
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.A == zhcVar2.A && zhcVar.d == zhcVar2.d && TextUtils.equals(zhcVar.n, zhcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new s8b(context, rxbVar);
    }

    @Override
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.d == zhcVar2.d) {
            return true;
        }
        return false;
    }
}
