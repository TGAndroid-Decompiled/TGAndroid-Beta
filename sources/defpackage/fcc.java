package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class fcc extends fgc {
    static {
        fgc.h(new fgc());
    }

    public static ggc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, gc6 gc6Var, View.OnClickListener onClickListener2) {
        ggc L = ggc.L(fcc.class);
        L.d = i;
        L.m = charSequence;
        L.f = z;
        L.u = false;
        L.E = onClickListener;
        L.H = gc6Var;
        L.F = onClickListener2;
        return L;
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        gc6 gc6Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        gcc gccVar = (gcc) view;
        CharSequence charSequence = ggcVar.m;
        boolean z4 = ggcVar.f;
        View.OnClickListener onClickListener = ggcVar.E;
        Object obj = ggcVar.H;
        if (obj != null) {
            gc6Var = (gc6) obj;
        } else {
            gc6Var = null;
        }
        boolean z5 = ggcVar.u;
        View.OnClickListener onClickListener2 = ggcVar.F;
        ImageView imageView2 = gccVar.n;
        TextView textView = gccVar.d;
        dcc dccVar = gccVar.c;
        ecc eccVar = gccVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = an.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        sg6[] sg6VarArr = (sg6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), sg6.class);
        if (sg6VarArr != null) {
            while (i5 < sg6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(sg6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(sg6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(sg6VarArr[i5]);
                int i6 = i5;
                sg6 sg6Var = sg6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                sg6 sg6Var2 = new sg6(eccVar, sg6Var.a, sg6Var.d, null);
                sg6 sg6Var3 = sg6VarArr[i6];
                sg6Var2.f = sg6Var3.f;
                sg6Var2.h = sg6Var3.h;
                sg6Var2.n = sg6Var3.n;
                if (sg6Var3.n && vo2.h(jwb.w0(jwb.G6, gccVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, sg6VarArr[i6].h);
                    imageView = imageView2;
                    sg6Var2.a(jwb.r1(Math.min(1.0f, 0.07f / max), -1), jwb.r1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(sg6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (gccVar.h && !z4) {
            z2 = 0;
            dccVar.setVisibility(0);
            eccVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = dccVar.animate().alpha(0.0f).withEndAction(new hub(gccVar, (byte) 17));
            TimeInterpolator timeInterpolator = r63.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            eccVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            dccVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            eccVar.setVisibility(i2);
        }
        gccVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        gccVar.setClipChildren(z4);
        dccVar.setText(spannableStringBuilder);
        eccVar.setText(spannableStringBuilder);
        if (!z7 && (sg6VarArr == null || sg6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        eccVar.setTextIsSelectable(z3);
        eccVar.setOnLinkPressListener(gc6Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        gccVar.b = z;
        gccVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        if (TextUtils.equals(ggcVar.m, ggcVar2.m) && ggcVar.f == ggcVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new gcc(context, ewbVar);
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.d == ggcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
