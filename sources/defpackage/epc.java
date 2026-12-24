package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
public final class epc extends gtc {
    static {
        gtc.h(new gtc());
    }

    public static htc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, uj6 uj6Var, View.OnClickListener onClickListener2) {
        htc M = htc.M(epc.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = uj6Var;
        M.F = onClickListener2;
        return M;
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        uj6 uj6Var;
        CharSequence cloneSpans;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ImageView imageView;
        fpc fpcVar = (fpc) view;
        CharSequence charSequence = htcVar.m;
        boolean z4 = htcVar.f;
        View.OnClickListener onClickListener = htcVar.E;
        Object obj = htcVar.H;
        if (obj != null) {
            uj6Var = (uj6) obj;
        } else {
            uj6Var = null;
        }
        boolean z5 = htcVar.u;
        View.OnClickListener onClickListener2 = htcVar.F;
        ImageView imageView2 = fpcVar.n;
        TextView textView = fpcVar.d;
        cpc cpcVar = fpcVar.c;
        dpc dpcVar = fpcVar.f;
        if (charSequence == null) {
            cloneSpans = "";
        } else {
            cloneSpans = co.cloneSpans(charSequence);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cloneSpans);
        int i5 = 0;
        go6[] go6VarArr = (go6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), go6.class);
        if (go6VarArr != null) {
            while (i5 < go6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(go6VarArr[i5]);
                int spanEnd = spannableStringBuilder.getSpanEnd(go6VarArr[i5]);
                boolean z6 = z5;
                spannableStringBuilder.removeSpan(go6VarArr[i5]);
                int i6 = i5;
                go6 go6Var = go6VarArr[i6];
                View.OnClickListener onClickListener3 = onClickListener2;
                go6 go6Var2 = new go6(dpcVar, go6Var.a, go6Var.d, null);
                go6 go6Var3 = go6VarArr[i6];
                go6Var2.f = go6Var3.f;
                go6Var2.h = go6Var3.h;
                go6Var2.n = go6Var3.n;
                if (go6Var3.n && or2.h(l8c.u0(l8c.A6, fpcVar.a)) > 0.5d) {
                    float max = Math.max(0.05f, go6VarArr[i6].h);
                    imageView = imageView2;
                    go6Var2.a(l8c.q1(Math.min(1.0f, 0.07f / max), -1), l8c.q1(Math.min(1.0f, 0.115f / max), -1));
                } else {
                    imageView = imageView2;
                }
                spannableStringBuilder.setSpan(go6Var2, spanStart, spanEnd, 33);
                i5 = i6 + 1;
                z5 = z6;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z7 = z5;
        ImageView imageView3 = imageView2;
        if (fpcVar.h && !z4) {
            z2 = 0;
            cpcVar.setVisibility(0);
            dpcVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = cpcVar.animate().alpha(0.0f).withEndAction(new bpc(fpcVar, (byte) 0));
            TimeInterpolator timeInterpolator = m93.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            dpcVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        } else {
            z2 = 0;
            if (z4) {
                i = 0;
            } else {
                i = 8;
            }
            cpcVar.setVisibility(i);
            if (!z4) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            dpcVar.setVisibility(i2);
        }
        fpcVar.h = z4;
        if (z4) {
            i3 = z2;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        textView.setOnClickListener(onClickListener);
        fpcVar.setClipChildren(z4);
        cpcVar.setText(spannableStringBuilder);
        dpcVar.setText(spannableStringBuilder);
        if (!z7 && (go6VarArr == null || go6VarArr.length == 0)) {
            z3 = true;
        } else {
            z3 = z2;
        }
        dpcVar.setTextIsSelectable(z3);
        dpcVar.setOnLinkPressListener(uj6Var);
        if (onClickListener4 != null) {
            i4 = z2;
        } else {
            i4 = 8;
        }
        imageView3.setVisibility(i4);
        imageView3.setOnClickListener(onClickListener4);
        fpcVar.b = z;
        fpcVar.setWillNotDraw(!z);
    }

    @Override
    public final boolean c(htc htcVar, htc htcVar2) {
        if (TextUtils.equals(htcVar.m, htcVar2.m) && htcVar.f == htcVar2.f) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new fpc(context, h8cVar);
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        if (htcVar.d == htcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
