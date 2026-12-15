package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class u8b extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    public static gic i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        String e;
        gic M = gic.M(u8b.class);
        M.d = i;
        M.A = i2;
        long j = tL_starsTopupOption.stars;
        M.C = j;
        M.m = hi6.H(' ', "StarsCount", (int) j);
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
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        float f;
        v8b v8bVar = (v8b) view;
        int i = gicVar.A;
        CharSequence charSequence = gicVar.m;
        CharSequence charSequence2 = gicVar.n;
        jo joVar = v8bVar.e;
        TextView textView = v8bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        v8bVar.n = i;
        if (!equals) {
            v8bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (v8bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                v8bVar.f = spannableString;
                spannableString.setSpan(new qh6(bm.M(55.0f), joVar), 0, v8bVar.f.length(), 33);
            }
            charSequence2 = v8bVar.f;
        }
        joVar.setText(charSequence2);
        if (hi6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (equals) {
            textView.animate().translationX(f * (i - 1) * bm.M(2.66f)).setDuration(320L).setInterpolator(f73.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * bm.M(2.66f));
        }
        v8bVar.h = z;
        v8bVar.invalidate();
    }

    @Override
    public final boolean c(gic gicVar, gic gicVar2) {
        if (gicVar.A == gicVar2.A && gicVar.d == gicVar2.d && TextUtils.equals(gicVar.n, gicVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new v8b(context, yxbVar);
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        if (gicVar.d == gicVar2.d) {
            return true;
        }
        return false;
    }
}
