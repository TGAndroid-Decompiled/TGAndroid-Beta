package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class jec extends jic {
    static {
        jic.h(new jic());
    }

    public static kic i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, hd6 hd6Var, View.OnClickListener onClickListener2) {
        kic M = kic.M(jec.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = hd6Var;
        M.F = onClickListener2;
        return M;
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        hd6 hd6Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        kec kecVar = (kec) view;
        CharSequence charSequence = kicVar.m;
        boolean z4 = kicVar.f;
        View.OnClickListener onClickListener = kicVar.E;
        Object obj = kicVar.H;
        if (obj != null) {
            hd6Var = (hd6) obj;
        } else {
            hd6Var = null;
        }
        boolean z5 = kicVar.u;
        View.OnClickListener onClickListener2 = kicVar.F;
        ImageView imageView2 = kecVar.n;
        TextView textView = kecVar.d;
        hec hecVar = kecVar.c;
        iec iecVar = kecVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = bn.cloneSpans(charSequence);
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
                th6 th6Var2 = new th6(iecVar, th6Var.a, th6Var.d, null);
                th6 th6Var3 = th6VarArr[i6];
                th6Var2.f = th6Var3.f;
                th6Var2.h = th6Var3.h;
                th6Var2.n = th6Var3.n;
                if (th6Var3.n && hp2.h(gyb.u0(gyb.A6, kecVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, th6VarArr[i6].h);
                    imageView = imageView2;
                    th6Var2.a(gyb.p1(Math.min(1.0f, 0.07f / max), -1), gyb.p1(Math.min(1.0f, 0.115f / max), -1));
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
        if (kecVar.h && !z4) {
            z2 = 0;
            hecVar.setVisibility(0);
            iecVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = hecVar.animate().alpha(0.0f).withEndAction(new wrb(kecVar, (byte) 21));
            TimeInterpolator timeInterpolator = f73.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            iecVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            hecVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            iecVar.setVisibility(i2);
        }
        kecVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        kecVar.setClipChildren(z4);
        hecVar.setText(spannableStringBuilder);
        iecVar.setText(spannableStringBuilder);
        if (!z7 && (th6VarArr == null || th6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        iecVar.setTextIsSelectable(z3);
        iecVar.setOnLinkPressListener(hd6Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        kecVar.b = z;
        kecVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(kic kicVar, kic kicVar2) {
        if (TextUtils.equals(kicVar.m, kicVar2.m) && kicVar.f == kicVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new kec(context, cybVar);
    }

    @Override
    public final boolean e(kic kicVar, kic kicVar2) {
        if (kicVar.d == kicVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
