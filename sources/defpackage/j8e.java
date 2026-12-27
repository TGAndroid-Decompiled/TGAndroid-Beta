package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class j8e extends kce {
    static {
        kce.h(new kce());
    }

    public static lce i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, oj6 oj6Var, View.OnClickListener onClickListener2) {
        lce M = lce.M(j8e.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = oj6Var;
        M.F = onClickListener2;
        return M;
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        oj6 oj6Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        k8e k8eVar = (k8e) view;
        CharSequence charSequence = lceVar.m;
        boolean z4 = lceVar.f;
        View.OnClickListener onClickListener = lceVar.E;
        Object obj = lceVar.H;
        if (obj != null) {
            oj6Var = (oj6) obj;
        } else {
            oj6Var = null;
        }
        boolean z5 = lceVar.u;
        View.OnClickListener onClickListener2 = lceVar.F;
        ImageView imageView2 = k8eVar.n;
        TextView textView = k8eVar.d;
        h8e h8eVar = k8eVar.c;
        i8e i8eVar = k8eVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = ao.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        zn6[] zn6VarArr = (zn6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), zn6.class);
        if (zn6VarArr != null) {
            while (i5 < zn6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(zn6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(zn6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(zn6VarArr[i5]);
                int i6 = i5;
                zn6 zn6Var = zn6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                zn6 zn6Var2 = new zn6(i8eVar, zn6Var.a, zn6Var.d, null);
                zn6 zn6Var3 = zn6VarArr[i6];
                zn6Var2.f = zn6Var3.f;
                zn6Var2.h = zn6Var3.h;
                zn6Var2.n = zn6Var3.n;
                if (zn6Var3.n && gr2.h(ord.u0(ord.A6, k8eVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, zn6VarArr[i6].h);
                    imageView = imageView2;
                    zn6Var2.a(ord.q1(Math.min(1.0f, 0.07f / max), -1), ord.q1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(zn6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (k8eVar.h && !z4) {
            z2 = 0;
            h8eVar.setVisibility(0);
            i8eVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = h8eVar.animate().alpha(0.0f).withEndAction(new g8e(k8eVar, (byte) 0));
            TimeInterpolator timeInterpolator = d93.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            i8eVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            h8eVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            i8eVar.setVisibility(i2);
        }
        k8eVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        k8eVar.setClipChildren(z4);
        h8eVar.setText(spannableStringBuilder);
        i8eVar.setText(spannableStringBuilder);
        if (!z7 && (zn6VarArr == null || zn6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        i8eVar.setTextIsSelectable(z3);
        i8eVar.setOnLinkPressListener(oj6Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        k8eVar.b = z;
        k8eVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(lce lceVar, lce lceVar2) {
        if (TextUtils.equals(lceVar.m, lceVar2.m) && lceVar.f == lceVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new k8e(context, krdVar);
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        if (lceVar.d == lceVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
