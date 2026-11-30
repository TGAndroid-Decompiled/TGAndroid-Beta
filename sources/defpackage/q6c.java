package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class q6c extends sac {
    static {
        sac.h(new sac());
    }

    public static tac i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, r76 r76Var, View.OnClickListener onClickListener2) {
        tac K = tac.K(q6c.class);
        K.d = i;
        K.m = charSequence;
        K.f = z;
        K.u = false;
        K.E = onClickListener;
        K.H = r76Var;
        K.F = onClickListener2;
        return K;
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        r76 r76Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        r6c r6cVar = (r6c) view;
        CharSequence charSequence = tacVar.m;
        boolean z4 = tacVar.f;
        View.OnClickListener onClickListener = tacVar.E;
        Object obj = tacVar.H;
        if (obj != null) {
            r76Var = (r76) obj;
        } else {
            r76Var = null;
        }
        boolean z5 = tacVar.u;
        View.OnClickListener onClickListener2 = tacVar.F;
        ImageView imageView2 = r6cVar.n;
        TextView textView = r6cVar.d;
        o6c o6cVar = r6cVar.c;
        p6c p6cVar = r6cVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = gm.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        cc6[] cc6VarArr = (cc6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cc6.class);
        if (cc6VarArr != null) {
            while (i5 < cc6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(cc6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(cc6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(cc6VarArr[i5]);
                int i6 = i5;
                cc6 cc6Var = cc6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                cc6 cc6Var2 = new cc6(p6cVar, cc6Var.a, cc6Var.d, null);
                cc6 cc6Var3 = cc6VarArr[i6];
                cc6Var2.f = cc6Var3.f;
                cc6Var2.h = cc6Var3.h;
                cc6Var2.n = cc6Var3.n;
                if (cc6Var3.n && en2.h(pqb.v0(pqb.G6, r6cVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, cc6VarArr[i6].h);
                    imageView = imageView2;
                    cc6Var2.a(pqb.p1(Math.min(1.0f, 0.07f / max), -1), pqb.p1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(cc6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (r6cVar.h && !z4) {
            z2 = 0;
            o6cVar.setVisibility(0);
            p6cVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = o6cVar.animate().alpha(0.0f).withEndAction(new l1c(r6cVar, (byte) 3));
            TimeInterpolator timeInterpolator = t43.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            p6cVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            o6cVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            p6cVar.setVisibility(i2);
        }
        r6cVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        r6cVar.setClipChildren(z4);
        o6cVar.setText(spannableStringBuilder);
        p6cVar.setText(spannableStringBuilder);
        if (!z7 && (cc6VarArr == null || cc6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        p6cVar.setTextIsSelectable(z3);
        p6cVar.setOnLinkPressListener(r76Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        r6cVar.b = z;
        r6cVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(tac tacVar, tac tacVar2) {
        if (TextUtils.equals(tacVar.m, tacVar2.m) && tacVar.f == tacVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new r6c(context, kqbVar);
    }

    @Override
    public final boolean e(tac tacVar, tac tacVar2) {
        if (tacVar.d == tacVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
