package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class o1b extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    public static tac i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        String e;
        tac K = tac.K(o1b.class);
        K.d = i;
        K.A = i2;
        long j = tL_starsTopupOption.stars;
        K.C = j;
        K.m = sc6.H(' ', "StarsCount", (int) j);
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
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        float f;
        p1b p1bVar = (p1b) view;
        int i = tacVar.A;
        CharSequence charSequence = tacVar.m;
        CharSequence charSequence2 = tacVar.n;
        hn hnVar = p1bVar.e;
        TextView textView = p1bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        p1bVar.n = i;
        if (!equals) {
            p1bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (p1bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                p1bVar.f = spannableString;
                spannableString.setSpan(new cc6(gl.M(55.0f), hnVar), 0, p1bVar.f.length(), 33);
            }
            charSequence2 = p1bVar.f;
        }
        hnVar.setText(charSequence2);
        if (sc6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (equals) {
            textView.animate().translationX(f * (i - 1) * gl.M(2.66f)).setDuration(320L).setInterpolator(t43.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * gl.M(2.66f));
        }
        p1bVar.h = z;
        p1bVar.invalidate();
    }

    @Override
    public final boolean c(tac tacVar, tac tacVar2) {
        if (tacVar.A == tacVar2.A && tacVar.d == tacVar2.d && TextUtils.equals(tacVar.n, tacVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new p1b(context, kqbVar);
    }

    @Override
    public final boolean e(tac tacVar, tac tacVar2) {
        if (tacVar.d == tacVar2.d) {
            return true;
        }
        return false;
    }
}
