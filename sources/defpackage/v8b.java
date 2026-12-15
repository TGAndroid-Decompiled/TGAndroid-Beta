package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class v8b extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    public static iic i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        String e;
        iic M = iic.M(v8b.class);
        M.d = i;
        M.A = i2;
        long j = tL_starsTopupOption.stars;
        M.C = j;
        M.m = ii6.H(' ', "StarsCount", (int) j);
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
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        float f;
        w8b w8bVar = (w8b) view;
        int i = iicVar.A;
        CharSequence charSequence = iicVar.m;
        CharSequence charSequence2 = iicVar.n;
        jo joVar = w8bVar.e;
        TextView textView = w8bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        w8bVar.n = i;
        if (!equals) {
            w8bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (w8bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                w8bVar.f = spannableString;
                spannableString.setSpan(new rh6(bm.M(55.0f), joVar), 0, w8bVar.f.length(), 33);
            }
            charSequence2 = w8bVar.f;
        }
        joVar.setText(charSequence2);
        if (ii6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (equals) {
            textView.animate().translationX(f * (i - 1) * bm.M(2.66f)).setDuration(320L).setInterpolator(f73.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * bm.M(2.66f));
        }
        w8bVar.h = z;
        w8bVar.invalidate();
    }

    @Override
    public final boolean c(iic iicVar, iic iicVar2) {
        if (iicVar.A == iicVar2.A && iicVar.d == iicVar2.d && TextUtils.equals(iicVar.n, iicVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new w8b(context, aybVar);
    }

    @Override
    public final boolean e(iic iicVar, iic iicVar2) {
        if (iicVar.d == iicVar2.d) {
            return true;
        }
        return false;
    }
}
