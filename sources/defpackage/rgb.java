package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class rgb extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    public static zqc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        String e;
        zqc M = zqc.M(rgb.class);
        M.d = i;
        M.A = i2;
        long j = tL_starsTopupOption.stars;
        M.C = j;
        M.m = on6.H(' ', "StarsCount", (int) j);
        if (tL_starsTopupOption.loadingStorePrice) {
            e = null;
        } else {
            e = yj0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        }
        M.n = e;
        M.H = tL_starsTopupOption;
        return M;
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        float f;
        sgb sgbVar = (sgb) view;
        int i = zqcVar.A;
        CharSequence charSequence = zqcVar.m;
        CharSequence charSequence2 = zqcVar.n;
        ko koVar = sgbVar.e;
        TextView textView = sgbVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        sgbVar.n = i;
        if (!equals) {
            sgbVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (sgbVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                sgbVar.f = spannableString;
                spannableString.setSpan(new xm6(cm.M(55.0f), koVar), 0, sgbVar.f.length(), 33);
            }
            charSequence2 = sgbVar.f;
        }
        koVar.setText(charSequence2);
        if (on6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (equals) {
            textView.animate().translationX(f * (i - 1) * cm.M(2.66f)).setDuration(320L).setInterpolator(i83.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * cm.M(2.66f));
        }
        sgbVar.h = z;
        sgbVar.invalidate();
    }

    @Override
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.A == zqcVar2.A && zqcVar.d == zqcVar2.d && TextUtils.equals(zqcVar.n, zqcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new sgb(context, f6cVar);
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.d == zqcVar2.d) {
            return true;
        }
        return false;
    }
}
