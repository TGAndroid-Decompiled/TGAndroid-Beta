package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class n6b extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    public static yfc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        String e;
        yfc L = yfc.L(n6b.class);
        L.d = i;
        L.A = i2;
        long j = tL_starsTopupOption.stars;
        L.C = j;
        L.m = fg6.H(' ', "StarsCount", (int) j);
        if (tL_starsTopupOption.loadingStorePrice) {
            e = null;
        } else {
            e = gj0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        }
        L.n = e;
        L.H = tL_starsTopupOption;
        return L;
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        float f;
        o6b o6bVar = (o6b) view;
        int i = yfcVar.A;
        CharSequence charSequence = yfcVar.m;
        CharSequence charSequence2 = yfcVar.n;
        ao aoVar = o6bVar.e;
        TextView textView = o6bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        o6bVar.n = i;
        if (!equals) {
            o6bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (o6bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                o6bVar.f = spannableString;
                spannableString.setSpan(new of6(ul.M(55.0f), aoVar), 0, o6bVar.f.length(), 33);
            }
            charSequence2 = o6bVar.f;
        }
        aoVar.setText(charSequence2);
        if (fg6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (equals) {
            textView.animate().translationX(f * (i - 1) * ul.M(2.66f)).setDuration(320L).setInterpolator(n63.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * ul.M(2.66f));
        }
        o6bVar.h = z;
        o6bVar.invalidate();
    }

    @Override
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.A == yfcVar2.A && yfcVar.d == yfcVar2.d && TextUtils.equals(yfcVar.n, yfcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new o6b(context, nvbVar);
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.d == yfcVar2.d) {
            return true;
        }
        return false;
    }
}
