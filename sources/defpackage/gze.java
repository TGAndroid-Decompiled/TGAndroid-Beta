package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class gze extends c3f {
    static {
        c3f.h(new c3f());
    }

    public static d3f i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, jd6 jd6Var, View.OnClickListener onClickListener2) {
        d3f M = d3f.M(gze.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = jd6Var;
        M.F = onClickListener2;
        return M;
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        jd6 jd6Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        hze hzeVar = (hze) view;
        CharSequence charSequence = d3fVar.m;
        boolean z4 = d3fVar.f;
        View.OnClickListener onClickListener = d3fVar.E;
        Object obj = d3fVar.H;
        if (obj != null) {
            jd6Var = (jd6) obj;
        } else {
            jd6Var = null;
        }
        boolean z5 = d3fVar.u;
        View.OnClickListener onClickListener2 = d3fVar.F;
        ImageView imageView2 = hzeVar.n;
        TextView textView = hzeVar.d;
        eze ezeVar = hzeVar.c;
        fze fzeVar = hzeVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = nn.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        th6[] th6VarArr = (th6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), th6.class);
        if (th6VarArr != null) {
            while (i5 < th6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(th6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(th6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(th6VarArr[i5]);
                int i6 = i5;
                th6 th6Var = th6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                th6 th6Var2 = new th6(fzeVar, th6Var.a, th6Var.d, null);
                th6 th6Var3 = th6VarArr[i6];
                th6Var2.f = th6Var3.f;
                th6Var2.h = th6Var3.h;
                th6Var2.n = th6Var3.n;
                if (th6Var3.n && ro2.h(aje.u0(aje.A6, hzeVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, th6VarArr[i6].h);
                    imageView = imageView2;
                    th6Var2.a(aje.q1(Math.min(1.0f, 0.07f / max), -1), aje.q1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(th6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (hzeVar.h && !z4) {
            z2 = 0;
            ezeVar.setVisibility(0);
            fzeVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = ezeVar.animate().alpha(0.0f).withEndAction(new dwe(hzeVar, (byte) 3));
            TimeInterpolator timeInterpolator = h63.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            fzeVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            ezeVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            fzeVar.setVisibility(i2);
        }
        hzeVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        hzeVar.setClipChildren(z4);
        ezeVar.setText(spannableStringBuilder);
        fzeVar.setText(spannableStringBuilder);
        if (!z7 && (th6VarArr == null || th6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        fzeVar.setTextIsSelectable(z3);
        fzeVar.setOnLinkPressListener(jd6Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        hzeVar.b = z;
        hzeVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        if (TextUtils.equals(d3fVar.m, d3fVar2.m) && d3fVar.f == d3fVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new hze(context, wieVar);
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.d == d3fVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
