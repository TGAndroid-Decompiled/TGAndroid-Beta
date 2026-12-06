package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class rbc extends xfc {
    static {
        xfc.h(new xfc());
    }

    public static yfc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, cb6 cb6Var, View.OnClickListener onClickListener2) {
        yfc L = yfc.L(rbc.class);
        L.d = i;
        L.m = charSequence;
        L.f = z;
        L.u = false;
        L.E = onClickListener;
        L.H = cb6Var;
        L.F = onClickListener2;
        return L;
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        cb6 cb6Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        sbc sbcVar = (sbc) view;
        CharSequence charSequence = yfcVar.m;
        boolean z4 = yfcVar.f;
        View.OnClickListener onClickListener = yfcVar.E;
        Object obj = yfcVar.H;
        if (obj != null) {
            cb6Var = (cb6) obj;
        } else {
            cb6Var = null;
        }
        boolean z5 = yfcVar.u;
        View.OnClickListener onClickListener2 = yfcVar.F;
        ImageView imageView2 = sbcVar.n;
        TextView textView = sbcVar.d;
        pbc pbcVar = sbcVar.c;
        qbc qbcVar = sbcVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = um.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        of6[] of6VarArr = (of6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), of6.class);
        if (of6VarArr != null) {
            while (i5 < of6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(of6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(of6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(of6VarArr[i5]);
                int i6 = i5;
                of6 of6Var = of6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                of6 of6Var2 = new of6(qbcVar, of6Var.a, of6Var.d, null);
                of6 of6Var3 = of6VarArr[i6];
                of6Var2.f = of6Var3.f;
                of6Var2.h = of6Var3.h;
                of6Var2.n = of6Var3.n;
                if (of6Var3.n && qo2.h(svb.w0(svb.G6, sbcVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, of6VarArr[i6].h);
                    imageView = imageView2;
                    of6Var2.a(svb.r1(Math.min(1.0f, 0.07f / max), -1), svb.r1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(of6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (sbcVar.h && !z4) {
            z2 = 0;
            pbcVar.setVisibility(0);
            qbcVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = pbcVar.animate().alpha(0.0f).withEndAction(new wub(sbcVar, (byte) 13));
            TimeInterpolator timeInterpolator = n63.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            qbcVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            pbcVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            qbcVar.setVisibility(i2);
        }
        sbcVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        sbcVar.setClipChildren(z4);
        pbcVar.setText(spannableStringBuilder);
        qbcVar.setText(spannableStringBuilder);
        if (!z7 && (of6VarArr == null || of6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        qbcVar.setTextIsSelectable(z3);
        qbcVar.setOnLinkPressListener(cb6Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        sbcVar.b = z;
        sbcVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        if (TextUtils.equals(yfcVar.m, yfcVar2.m) && yfcVar.f == yfcVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new sbc(context, nvbVar);
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.d == yfcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
