package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class fec extends fic {
    static {
        fic.h(new fic());
    }

    public static gic i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, ed6 ed6Var, View.OnClickListener onClickListener2) {
        gic M = gic.M(fec.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = ed6Var;
        M.F = onClickListener2;
        return M;
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ed6 ed6Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        gec gecVar = (gec) view;
        CharSequence charSequence = gicVar.m;
        boolean z4 = gicVar.f;
        View.OnClickListener onClickListener = gicVar.E;
        Object obj = gicVar.H;
        if (obj != null) {
            ed6Var = (ed6) obj;
        } else {
            ed6Var = null;
        }
        boolean z5 = gicVar.u;
        View.OnClickListener onClickListener2 = gicVar.F;
        ImageView imageView2 = gecVar.n;
        TextView textView = gecVar.d;
        dec decVar = gecVar.c;
        eec eecVar = gecVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = bn.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        qh6[] qh6VarArr = (qh6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), qh6.class);
        if (qh6VarArr != null) {
            while (i5 < qh6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(qh6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(qh6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(qh6VarArr[i5]);
                int i6 = i5;
                qh6 qh6Var = qh6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                qh6 qh6Var2 = new qh6(eecVar, qh6Var.a, qh6Var.d, null);
                qh6 qh6Var3 = qh6VarArr[i6];
                qh6Var2.f = qh6Var3.f;
                qh6Var2.h = qh6Var3.h;
                qh6Var2.n = qh6Var3.n;
                if (qh6Var3.n && hp2.h(cyb.u0(cyb.A6, gecVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, qh6VarArr[i6].h);
                    imageView = imageView2;
                    qh6Var2.a(cyb.p1(Math.min(1.0f, 0.07f / max), -1), cyb.p1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(qh6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (gecVar.h && !z4) {
            z2 = 0;
            decVar.setVisibility(0);
            eecVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = decVar.animate().alpha(0.0f).withEndAction(new cub(gecVar, (byte) 20));
            TimeInterpolator timeInterpolator = f73.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            eecVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            decVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            eecVar.setVisibility(i2);
        }
        gecVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        gecVar.setClipChildren(z4);
        decVar.setText(spannableStringBuilder);
        eecVar.setText(spannableStringBuilder);
        if (!z7 && (qh6VarArr == null || qh6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        eecVar.setTextIsSelectable(z3);
        eecVar.setOnLinkPressListener(ed6Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        gecVar.b = z;
        gecVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(gic gicVar, gic gicVar2) {
        if (TextUtils.equals(gicVar.m, gicVar2.m) && gicVar.f == gicVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new gec(context, yxbVar);
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        if (gicVar.d == gicVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
