package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class lbc extends qfc {
    static {
        qfc.h(new qfc());
    }

    public static rfc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, xa6 xa6Var, View.OnClickListener onClickListener2) {
        rfc L = rfc.L(lbc.class);
        L.d = i;
        L.m = charSequence;
        L.f = z;
        L.u = false;
        L.E = onClickListener;
        L.H = xa6Var;
        L.F = onClickListener2;
        return L;
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        xa6 xa6Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        mbc mbcVar = (mbc) view;
        CharSequence charSequence = rfcVar.m;
        boolean z4 = rfcVar.f;
        View.OnClickListener onClickListener = rfcVar.E;
        Object obj = rfcVar.H;
        if (obj != null) {
            xa6Var = (xa6) obj;
        } else {
            xa6Var = null;
        }
        boolean z5 = rfcVar.u;
        View.OnClickListener onClickListener2 = rfcVar.F;
        ImageView imageView2 = mbcVar.n;
        TextView textView = mbcVar.d;
        jbc jbcVar = mbcVar.c;
        kbc kbcVar = mbcVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = pm.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        jf6[] jf6VarArr = (jf6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), jf6.class);
        if (jf6VarArr != null) {
            while (i5 < jf6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(jf6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(jf6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(jf6VarArr[i5]);
                int i6 = i5;
                jf6 jf6Var = jf6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                jf6 jf6Var2 = new jf6(kbcVar, jf6Var.a, jf6Var.d, null);
                jf6 jf6Var3 = jf6VarArr[i6];
                jf6Var2.f = jf6Var3.f;
                jf6Var2.h = jf6Var3.h;
                jf6Var2.n = jf6Var3.n;
                if (jf6Var3.n && mo2.h(lvb.v0(lvb.G6, mbcVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, jf6VarArr[i6].h);
                    imageView = imageView2;
                    jf6Var2.a(lvb.p1(Math.min(1.0f, 0.07f / max), -1), lvb.p1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(jf6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (mbcVar.h && !z4) {
            z2 = 0;
            jbcVar.setVisibility(0);
            kbcVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = jbcVar.animate().alpha(0.0f).withEndAction(new pub(mbcVar, (byte) 13));
            TimeInterpolator timeInterpolator = j63.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            kbcVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            jbcVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            kbcVar.setVisibility(i2);
        }
        mbcVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        mbcVar.setClipChildren(z4);
        jbcVar.setText(spannableStringBuilder);
        kbcVar.setText(spannableStringBuilder);
        if (!z7 && (jf6VarArr == null || jf6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        kbcVar.setTextIsSelectable(z3);
        kbcVar.setOnLinkPressListener(xa6Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        mbcVar.b = z;
        mbcVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        if (TextUtils.equals(rfcVar.m, rfcVar2.m) && rfcVar.f == rfcVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new mbc(context, hvbVar);
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.d == rfcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
