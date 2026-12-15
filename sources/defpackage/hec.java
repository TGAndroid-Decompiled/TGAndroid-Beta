package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class hec extends hic {
    static {
        hic.h(new hic());
    }

    public static iic i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, fd6 fd6Var, View.OnClickListener onClickListener2) {
        iic M = iic.M(hec.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = fd6Var;
        M.F = onClickListener2;
        return M;
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        fd6 fd6Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        iec iecVar = (iec) view;
        CharSequence charSequence = iicVar.m;
        boolean z4 = iicVar.f;
        View.OnClickListener onClickListener = iicVar.E;
        Object obj = iicVar.H;
        if (obj != null) {
            fd6Var = (fd6) obj;
        } else {
            fd6Var = null;
        }
        boolean z5 = iicVar.u;
        View.OnClickListener onClickListener2 = iicVar.F;
        ImageView imageView2 = iecVar.n;
        TextView textView = iecVar.d;
        fec fecVar = iecVar.c;
        gec gecVar = iecVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = bn.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        rh6[] rh6VarArr = (rh6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), rh6.class);
        if (rh6VarArr != null) {
            while (i5 < rh6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(rh6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(rh6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(rh6VarArr[i5]);
                int i6 = i5;
                rh6 rh6Var = rh6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                rh6 rh6Var2 = new rh6(gecVar, rh6Var.a, rh6Var.d, null);
                rh6 rh6Var3 = rh6VarArr[i6];
                rh6Var2.f = rh6Var3.f;
                rh6Var2.h = rh6Var3.h;
                rh6Var2.n = rh6Var3.n;
                if (rh6Var3.n && hp2.h(eyb.u0(eyb.A6, iecVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, rh6VarArr[i6].h);
                    imageView = imageView2;
                    rh6Var2.a(eyb.p1(Math.min(1.0f, 0.07f / max), -1), eyb.p1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(rh6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (iecVar.h && !z4) {
            z2 = 0;
            fecVar.setVisibility(0);
            gecVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = fecVar.animate().alpha(0.0f).withEndAction(new fub(iecVar, (byte) 20));
            TimeInterpolator timeInterpolator = f73.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            gecVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            fecVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            gecVar.setVisibility(i2);
        }
        iecVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        iecVar.setClipChildren(z4);
        fecVar.setText(spannableStringBuilder);
        gecVar.setText(spannableStringBuilder);
        if (!z7 && (rh6VarArr == null || rh6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        gecVar.setTextIsSelectable(z3);
        gecVar.setOnLinkPressListener(fd6Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        iecVar.b = z;
        iecVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(iic iicVar, iic iicVar2) {
        if (TextUtils.equals(iicVar.m, iicVar2.m) && iicVar.f == iicVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new iec(context, aybVar);
    }

    @Override
    public final boolean e(iic iicVar, iic iicVar2) {
        if (iicVar.d == iicVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
