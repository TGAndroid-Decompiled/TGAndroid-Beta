package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class v8c extends bdc {
    static {
        bdc.h(new bdc());
    }

    public static cdc i(int i, String str, String str2, String str3, t8c t8cVar) {
        return j(i, str, str2, str3, t8cVar, false, null, null);
    }

    public static cdc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        cdc K = cdc.K(v8c.class);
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
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        View.OnClickListener onClickListener;
        int i;
        boolean z2;
        int i2;
        w8c w8cVar = (w8c) view;
        CharSequence charSequence = cdcVar.m;
        CharSequence charSequence2 = cdcVar.n;
        CharSequence charSequence3 = cdcVar.o;
        View.OnClickListener onClickListener2 = cdcVar.E;
        boolean z3 = cdcVar.e;
        View.OnClickListener onClickListener3 = cdcVar.F;
        Object obj = cdcVar.H;
        if (obj instanceof View.OnClickListener) {
            onClickListener = (View.OnClickListener) obj;
        } else {
            onClickListener = null;
        }
        LinearLayout linearLayout = w8cVar.r;
        LinearLayout linearLayout2 = w8cVar.h;
        LinearLayout linearLayout3 = w8cVar.b;
        w8cVar.c.setText(charSequence);
        w8cVar.d.setText(charSequence2);
        w8cVar.e.setText(charSequence3);
        ImageView imageView = w8cVar.f;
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
        w8cVar.n.a(z3, false);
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
        linearLayout.setOnClickListener(new dnb(w8cVar, onClickListener, (byte) 6));
        w8cVar.updateColors();
    }

    @Override
    public final boolean c(cdc cdcVar, cdc cdcVar2) {
        if (TextUtils.equals(cdcVar.m, cdcVar2.m) && TextUtils.equals(cdcVar.n, cdcVar2.n) && TextUtils.equals(cdcVar.o, cdcVar2.o) && cdcVar.F == cdcVar2.F) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new w8c(context, vsbVar);
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.d == cdcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
