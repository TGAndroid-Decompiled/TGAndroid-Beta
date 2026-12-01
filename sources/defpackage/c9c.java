package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class c9c extends edc {
    static {
        edc.h(new edc());
    }

    public static fdc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, s96 s96Var, View.OnClickListener onClickListener2) {
        fdc L = fdc.L(c9c.class);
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
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        s96 s96Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        d9c d9cVar = (d9c) view;
        CharSequence charSequence = fdcVar.m;
        boolean z4 = fdcVar.f;
        View.OnClickListener onClickListener = fdcVar.E;
        Object obj = fdcVar.H;
        if (obj != null) {
            s96Var = (s96) obj;
        } else {
            s96Var = null;
        }
        boolean z5 = fdcVar.u;
        View.OnClickListener onClickListener2 = fdcVar.F;
        ImageView imageView2 = d9cVar.n;
        TextView textView = d9cVar.d;
        a9c a9cVar = d9cVar.c;
        b9c b9cVar = d9cVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = gm.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        ee6[] ee6VarArr = (ee6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ee6.class);
        if (ee6VarArr != null) {
            while (i5 < ee6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(ee6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(ee6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(ee6VarArr[i5]);
                int i6 = i5;
                ee6 ee6Var = ee6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                ee6 ee6Var2 = new ee6(b9cVar, ee6Var.a, ee6Var.d, null);
                ee6 ee6Var3 = ee6VarArr[i6];
                ee6Var2.f = ee6Var3.f;
                ee6Var2.h = ee6Var3.h;
                ee6Var2.n = ee6Var3.n;
                if (ee6Var3.n && yn2.h(ctb.v0(ctb.G6, d9cVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, ee6VarArr[i6].h);
                    imageView = imageView2;
                    ee6Var2.a(ctb.p1(Math.min(1.0f, 0.07f / max), -1), ctb.p1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(ee6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (d9cVar.h && !z4) {
            z2 = 0;
            a9cVar.setVisibility(0);
            b9cVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = a9cVar.animate().alpha(0.0f).withEndAction(new ixb(d9cVar, (byte) 7));
            TimeInterpolator timeInterpolator = q53.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            b9cVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            a9cVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            b9cVar.setVisibility(i2);
        }
        d9cVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        d9cVar.setClipChildren(z4);
        a9cVar.setText(spannableStringBuilder);
        b9cVar.setText(spannableStringBuilder);
        if (!z7 && (ee6VarArr == null || ee6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        b9cVar.setTextIsSelectable(z3);
        b9cVar.setOnLinkPressListener(s96Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        d9cVar.b = z;
        d9cVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        if (TextUtils.equals(fdcVar.m, fdcVar2.m) && fdcVar.f == fdcVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new d9c(context, ysbVar);
    }

    @Override
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.d == fdcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
