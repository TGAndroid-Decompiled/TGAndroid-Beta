package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class e9c extends gdc {
    static {
        gdc.h(new gdc());
    }

    public static hdc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, s96 s96Var, View.OnClickListener onClickListener2) {
        hdc L = hdc.L(e9c.class);
        L.d = i;
        L.m = charSequence;
        L.f = z;
        L.u = false;
        L.E = onClickListener;
        L.H = s96Var;
        L.F = onClickListener2;
        return L;
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        s96 s96Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        f9c f9cVar = (f9c) view;
        CharSequence charSequence = hdcVar.m;
        boolean z4 = hdcVar.f;
        View.OnClickListener onClickListener = hdcVar.E;
        Object obj = hdcVar.H;
        if (obj != null) {
            s96Var = (s96) obj;
        } else {
            s96Var = null;
        }
        boolean z5 = hdcVar.u;
        View.OnClickListener onClickListener2 = hdcVar.F;
        ImageView imageView2 = f9cVar.n;
        TextView textView = f9cVar.d;
        c9c c9cVar = f9cVar.c;
        d9c d9cVar = f9cVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = gm.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        de6[] de6VarArr = (de6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), de6.class);
        if (de6VarArr != null) {
            while (i5 < de6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(de6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(de6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(de6VarArr[i5]);
                int i6 = i5;
                de6 de6Var = de6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                de6 de6Var2 = new de6(d9cVar, de6Var.a, de6Var.d, null);
                de6 de6Var3 = de6VarArr[i6];
                de6Var2.f = de6Var3.f;
                de6Var2.h = de6Var3.h;
                de6Var2.n = de6Var3.n;
                if (de6Var3.n && yn2.h(etb.v0(etb.G6, f9cVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, de6VarArr[i6].h);
                    imageView = imageView2;
                    de6Var2.a(etb.p1(Math.min(1.0f, 0.07f / max), -1), etb.p1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(de6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (f9cVar.h && !z4) {
            z2 = 0;
            c9cVar.setVisibility(0);
            d9cVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = c9cVar.animate().alpha(0.0f).withEndAction(new hxb(f9cVar, (byte) 9));
            TimeInterpolator timeInterpolator = q53.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            d9cVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            c9cVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            d9cVar.setVisibility(i2);
        }
        f9cVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        f9cVar.setClipChildren(z4);
        c9cVar.setText(spannableStringBuilder);
        d9cVar.setText(spannableStringBuilder);
        if (!z7 && (de6VarArr == null || de6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        d9cVar.setTextIsSelectable(z3);
        d9cVar.setOnLinkPressListener(s96Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        f9cVar.b = z;
        f9cVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(hdc hdcVar, hdc hdcVar2) {
        if (TextUtils.equals(hdcVar.m, hdcVar2.m) && hdcVar.f == hdcVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new f9c(context, atbVar);
    }

    @Override
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        if (hdcVar.d == hdcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
