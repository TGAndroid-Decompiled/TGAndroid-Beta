package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class s9c extends aec {
    static {
        aec.h(new aec());
    }

    public static bec i(int i, String str, String str2, String str3, q9c q9cVar) {
        return j(i, str, str2, str3, q9cVar, false, null, null);
    }

    public static bec j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        bec L = bec.L(s9c.class);
        L.d = i;
        L.m = str;
        L.n = str2;
        L.o = str3;
        L.E = onClickListener;
        L.e = z;
        L.F = onClickListener2;
        L.H = b0Var;
        return L;
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        View.OnClickListener onClickListener;
        int i;
        boolean z2;
        int i2;
        t9c t9cVar = (t9c) view;
        CharSequence charSequence = becVar.m;
        CharSequence charSequence2 = becVar.n;
        CharSequence charSequence3 = becVar.o;
        View.OnClickListener onClickListener2 = becVar.E;
        boolean z3 = becVar.e;
        View.OnClickListener onClickListener3 = becVar.F;
        Object obj = becVar.H;
        if (obj instanceof View.OnClickListener) {
            onClickListener = (View.OnClickListener) obj;
        } else {
            onClickListener = null;
        }
        LinearLayout linearLayout = t9cVar.r;
        LinearLayout linearLayout2 = t9cVar.h;
        LinearLayout linearLayout3 = t9cVar.b;
        t9cVar.c.setText(charSequence);
        t9cVar.d.setText(charSequence2);
        t9cVar.e.setText(charSequence3);
        ImageView imageView = t9cVar.f;
        int i3 = 8;
        if (onClickListener2 != null) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        linearLayout3.setOnClickListener(onClickListener2);
        if (onClickListener2 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        linearLayout3.setClickable(z2);
        t9cVar.n.a(z3, false);
        if (onClickListener3 != null) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        linearLayout2.setVisibility(i2);
        linearLayout2.setOnClickListener(onClickListener3);
        if (onClickListener != null) {
            i3 = 0;
        }
        linearLayout.setVisibility(i3);
        linearLayout.setOnClickListener(new znb(t9cVar, onClickListener, (byte) 6));
        t9cVar.updateColors();
    }

    @Override
    public final boolean c(bec becVar, bec becVar2) {
        if (TextUtils.equals(becVar.m, becVar2.m) && TextUtils.equals(becVar.n, becVar2.n) && TextUtils.equals(becVar.o, becVar2.o) && becVar.F == becVar2.F) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new t9c(context, rtbVar);
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        if (becVar.d == becVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
