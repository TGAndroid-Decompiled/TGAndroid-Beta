package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class p2f extends u6f {
    static {
        u6f.h(new u6f());
    }

    public static v6f i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, nd6 nd6Var, View.OnClickListener onClickListener2) {
        v6f M = v6f.M(p2f.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = nd6Var;
        M.F = onClickListener2;
        return M;
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        nd6 nd6Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        q2f q2fVar = (q2f) view;
        CharSequence charSequence = v6fVar.m;
        boolean z4 = v6fVar.f;
        View.OnClickListener onClickListener = v6fVar.E;
        Object obj = v6fVar.H;
        if (obj != null) {
            nd6Var = (nd6) obj;
        } else {
            nd6Var = null;
        }
        boolean z5 = v6fVar.u;
        View.OnClickListener onClickListener2 = v6fVar.F;
        ImageView imageView2 = q2fVar.n;
        TextView textView = q2fVar.d;
        n2f n2fVar = q2fVar.c;
        o2f o2fVar = q2fVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = nn.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        xh6[] xh6VarArr = (xh6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xh6.class);
        if (xh6VarArr != null) {
            while (i5 < xh6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(xh6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(xh6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(xh6VarArr[i5]);
                int i6 = i5;
                xh6 xh6Var = xh6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                xh6 xh6Var2 = new xh6(o2fVar, xh6Var.a, xh6Var.d, null);
                xh6 xh6Var3 = xh6VarArr[i6];
                xh6Var2.f = xh6Var3.f;
                xh6Var2.h = xh6Var3.h;
                xh6Var2.n = xh6Var3.n;
                if (xh6Var3.n && so2.h(yle.u0(yle.A6, q2fVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, xh6VarArr[i6].h);
                    imageView = imageView2;
                    xh6Var2.a(yle.q1(Math.min(1.0f, 0.07f / max), -1), yle.q1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(xh6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (q2fVar.h && !z4) {
            z2 = 0;
            n2fVar.setVisibility(0);
            o2fVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = n2fVar.animate().alpha(0.0f).withEndAction(new axe(q2fVar, (byte) 7));
            TimeInterpolator timeInterpolator = i63.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            o2fVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            n2fVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            o2fVar.setVisibility(i2);
        }
        q2fVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        q2fVar.setClipChildren(z4);
        n2fVar.setText(spannableStringBuilder);
        o2fVar.setText(spannableStringBuilder);
        if (!z7 && (xh6VarArr == null || xh6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        o2fVar.setTextIsSelectable(z3);
        o2fVar.setOnLinkPressListener(nd6Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        q2fVar.b = z;
        q2fVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        if (TextUtils.equals(v6fVar.m, v6fVar2.m) && v6fVar.f == v6fVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new q2f(context, uleVar);
    }

    @Override
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        if (v6fVar.d == v6fVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
