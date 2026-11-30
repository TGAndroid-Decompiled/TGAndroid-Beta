package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class m6c extends sac {
    static {
        sac.h(new sac());
    }

    public static tac i(int i, String str, String str2, String str3, k6c k6cVar) {
        return j(i, str, str2, str3, k6cVar, false, null, null);
    }

    public static tac j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        tac K = tac.K(m6c.class);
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
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        View.OnClickListener onClickListener;
        int i;
        boolean z2;
        int i2;
        n6c n6cVar = (n6c) view;
        CharSequence charSequence = tacVar.m;
        CharSequence charSequence2 = tacVar.n;
        CharSequence charSequence3 = tacVar.o;
        View.OnClickListener onClickListener2 = tacVar.E;
        boolean z3 = tacVar.e;
        View.OnClickListener onClickListener3 = tacVar.F;
        Object obj = tacVar.H;
        if (obj instanceof View.OnClickListener) {
            onClickListener = (View.OnClickListener) obj;
        } else {
            onClickListener = null;
        }
        LinearLayout linearLayout = n6cVar.r;
        LinearLayout linearLayout2 = n6cVar.h;
        LinearLayout linearLayout3 = n6cVar.b;
        n6cVar.c.setText(charSequence);
        n6cVar.d.setText(charSequence2);
        n6cVar.e.setText(charSequence3);
        ImageView imageView = n6cVar.f;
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
        n6cVar.n.a(z3, false);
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
        linearLayout.setOnClickListener(new slb(n6cVar, onClickListener, (byte) 5));
        n6cVar.updateColors();
    }

    @Override
    public final boolean c(tac tacVar, tac tacVar2) {
        if (TextUtils.equals(tacVar.m, tacVar2.m) && TextUtils.equals(tacVar.n, tacVar2.n) && TextUtils.equals(tacVar.o, tacVar2.o) && tacVar.F == tacVar2.F) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new n6c(context, kqbVar);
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
