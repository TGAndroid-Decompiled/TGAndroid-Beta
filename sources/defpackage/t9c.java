package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class t9c extends bec {
    static {
        bec.h(new bec());
    }

    public static cec i(int i, String str, String str2, String str3, r9c r9cVar) {
        return j(i, str, str2, str3, r9cVar, false, null, null);
    }

    public static cec j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        cec L = cec.L(t9c.class);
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
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        View.OnClickListener onClickListener;
        int i;
        boolean z2;
        int i2;
        u9c u9cVar = (u9c) view;
        CharSequence charSequence = cecVar.m;
        CharSequence charSequence2 = cecVar.n;
        CharSequence charSequence3 = cecVar.o;
        View.OnClickListener onClickListener2 = cecVar.E;
        boolean z3 = cecVar.e;
        View.OnClickListener onClickListener3 = cecVar.F;
        Object obj = cecVar.H;
        if (obj instanceof View.OnClickListener) {
            onClickListener = (View.OnClickListener) obj;
        } else {
            onClickListener = null;
        }
        LinearLayout linearLayout = u9cVar.r;
        LinearLayout linearLayout2 = u9cVar.h;
        LinearLayout linearLayout3 = u9cVar.b;
        u9cVar.c.setText(charSequence);
        u9cVar.d.setText(charSequence2);
        u9cVar.e.setText(charSequence3);
        ImageView imageView = u9cVar.f;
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
        u9cVar.n.a(z3, false);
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
        linearLayout.setOnClickListener(new aob(u9cVar, onClickListener, (byte) 6));
        u9cVar.updateColors();
    }

    @Override
    public final boolean c(cec cecVar, cec cecVar2) {
        if (TextUtils.equals(cecVar.m, cecVar2.m) && TextUtils.equals(cecVar.n, cecVar2.n) && TextUtils.equals(cecVar.o, cecVar2.o) && cecVar.F == cecVar2.F) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new u9c(context, stbVar);
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        if (cecVar.d == cecVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
