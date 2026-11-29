package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class a7c extends dbc {
    static {
        dbc.h(new dbc());
    }

    public static ebc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, m86 m86Var, View.OnClickListener onClickListener2) {
        ebc K = ebc.K(a7c.class);
        K.d = i;
        K.m = charSequence;
        K.f = z;
        K.u = false;
        K.E = onClickListener;
        K.H = m86Var;
        K.F = onClickListener2;
        return K;
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        m86 m86Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        b7c b7cVar = (b7c) view;
        CharSequence charSequence = ebcVar.m;
        boolean z4 = ebcVar.f;
        View.OnClickListener onClickListener = ebcVar.E;
        Object obj = ebcVar.H;
        if (obj != null) {
            m86Var = (m86) obj;
        } else {
            m86Var = null;
        }
        boolean z5 = ebcVar.u;
        View.OnClickListener onClickListener2 = ebcVar.F;
        ImageView imageView2 = b7cVar.n;
        TextView textView = b7cVar.d;
        y6c y6cVar = b7cVar.c;
        z6c z6cVar = b7cVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = hn.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        xc6[] xc6VarArr = (xc6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xc6.class);
        if (xc6VarArr != null) {
            while (i5 < xc6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(xc6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(xc6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(xc6VarArr[i5]);
                int i6 = i5;
                xc6 xc6Var = xc6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                xc6 xc6Var2 = new xc6(z6cVar, xc6Var.a, xc6Var.d, null);
                xc6 xc6Var3 = xc6VarArr[i6];
                xc6Var2.f = xc6Var3.f;
                xc6Var2.h = xc6Var3.h;
                xc6Var2.n = xc6Var3.n;
                if (xc6Var3.n && co2.h(brb.v0(brb.G6, b7cVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, xc6VarArr[i6].h);
                    imageView = imageView2;
                    xc6Var2.a(brb.p1(Math.min(1.0f, 0.07f / max), -1), brb.p1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(xc6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (b7cVar.h && !z4) {
            z2 = 0;
            y6cVar.setVisibility(0);
            z6cVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = y6cVar.animate().alpha(0.0f).withEndAction(new l0c(b7cVar, (byte) 5));
            TimeInterpolator timeInterpolator = r53.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            z6cVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            y6cVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            z6cVar.setVisibility(i2);
        }
        b7cVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        b7cVar.setClipChildren(z4);
        y6cVar.setText(spannableStringBuilder);
        z6cVar.setText(spannableStringBuilder);
        if (!z7 && (xc6VarArr == null || xc6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        z6cVar.setTextIsSelectable(z3);
        z6cVar.setOnLinkPressListener(m86Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        b7cVar.b = z;
        b7cVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        if (TextUtils.equals(ebcVar.m, ebcVar2.m) && ebcVar.f == ebcVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new b7c(context, wqbVar);
    }

    @Override
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.d == ebcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
