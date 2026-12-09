package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class lcc extends rgc {
    static {
        rgc.h(new rgc());
    }

    public static sgc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, hc6 hc6Var, View.OnClickListener onClickListener2) {
        sgc L = sgc.L(lcc.class);
        L.d = i;
        L.m = charSequence;
        L.f = z;
        L.u = false;
        L.E = onClickListener;
        L.H = hc6Var;
        L.F = onClickListener2;
        return L;
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        hc6 hc6Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        mcc mccVar = (mcc) view;
        CharSequence charSequence = sgcVar.m;
        boolean z4 = sgcVar.f;
        View.OnClickListener onClickListener = sgcVar.E;
        Object obj = sgcVar.H;
        if (obj != null) {
            hc6Var = (hc6) obj;
        } else {
            hc6Var = null;
        }
        boolean z5 = sgcVar.u;
        View.OnClickListener onClickListener2 = sgcVar.F;
        ImageView imageView2 = mccVar.n;
        TextView textView = mccVar.d;
        jcc jccVar = mccVar.c;
        kcc kccVar = mccVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = bn.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        tg6[] tg6VarArr = (tg6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), tg6.class);
        if (tg6VarArr != null) {
            while (i5 < tg6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(tg6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(tg6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(tg6VarArr[i5]);
                int i6 = i5;
                tg6 tg6Var = tg6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                tg6 tg6Var2 = new tg6(kccVar, tg6Var.a, tg6Var.d, null);
                tg6 tg6Var3 = tg6VarArr[i6];
                tg6Var2.f = tg6Var3.f;
                tg6Var2.h = tg6Var3.h;
                tg6Var2.n = tg6Var3.n;
                if (tg6Var3.n && vo2.h(nwb.w0(nwb.G6, mccVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, tg6VarArr[i6].h);
                    imageView = imageView2;
                    tg6Var2.a(nwb.r1(Math.min(1.0f, 0.07f / max), -1), nwb.r1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(tg6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (mccVar.h && !z4) {
            z2 = 0;
            jccVar.setVisibility(0);
            kccVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = jccVar.animate().alpha(0.0f).withEndAction(new psb(mccVar, (byte) 19));
            TimeInterpolator timeInterpolator = t63.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            kccVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            jccVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            kccVar.setVisibility(i2);
        }
        mccVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        mccVar.setClipChildren(z4);
        jccVar.setText(spannableStringBuilder);
        kccVar.setText(spannableStringBuilder);
        if (!z7 && (tg6VarArr == null || tg6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        kccVar.setTextIsSelectable(z3);
        kccVar.setOnLinkPressListener(hc6Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        mccVar.b = z;
        mccVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        if (TextUtils.equals(sgcVar.m, sgcVar2.m) && sgcVar.f == sgcVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new mcc(context, iwbVar);
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.d == sgcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
