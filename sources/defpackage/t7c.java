package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class t7c extends zbc {
    static {
        zbc.h(new zbc());
    }

    public static acc i(int i, String str, String str2, String str3, r7c r7cVar) {
        return j(i, str, str2, str3, r7cVar, false, null, null);
    }

    public static acc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        acc K = acc.K(t7c.class);
        K.d = i;
        K.m = str;
        K.n = str2;
        K.o = str3;
        K.E = onClickListener;
        K.e = z;
        K.F = onClickListener2;
        K.H = b0Var;
        return K;
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        View.OnClickListener onClickListener;
        int i;
        boolean z2;
        int i2;
        u7c u7cVar = (u7c) view;
        CharSequence charSequence = accVar.m;
        CharSequence charSequence2 = accVar.n;
        CharSequence charSequence3 = accVar.o;
        View.OnClickListener onClickListener2 = accVar.E;
        boolean z3 = accVar.e;
        View.OnClickListener onClickListener3 = accVar.F;
        Object obj = accVar.H;
        if (obj instanceof View.OnClickListener) {
            onClickListener = (View.OnClickListener) obj;
        } else {
            onClickListener = null;
        }
        LinearLayout linearLayout = u7cVar.r;
        LinearLayout linearLayout2 = u7cVar.h;
        LinearLayout linearLayout3 = u7cVar.b;
        u7cVar.c.setText(charSequence);
        u7cVar.d.setText(charSequence2);
        u7cVar.e.setText(charSequence3);
        ImageView imageView = u7cVar.f;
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
        u7cVar.n.a(z3, false);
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
        linearLayout.setOnClickListener(new anb(u7cVar, onClickListener, (byte) 5));
        u7cVar.updateColors();
    }

    @Override
    public final boolean c(acc accVar, acc accVar2) {
        if (TextUtils.equals(accVar.m, accVar2.m) && TextUtils.equals(accVar.n, accVar2.n) && TextUtils.equals(accVar.o, accVar2.o) && accVar.F == accVar2.F) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new u7c(context, trbVar);
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        if (accVar.d == accVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
