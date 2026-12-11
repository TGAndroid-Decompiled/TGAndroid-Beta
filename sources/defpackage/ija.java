package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ija extends fgc {
    static {
        fgc.h(new fgc());
    }

    public static ggc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        ggc L = ggc.L(ija.class);
        L.d = i;
        L.k = i4;
        L.m = charSequence;
        L.n = charSequence2;
        L.o = charSequence3;
        L.C = (i3 << 32) | (i2 & 4294967295L);
        return L;
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        boolean z2;
        int i;
        float f;
        long j = ggcVar.C;
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        jja jjaVar = (jja) view;
        int i4 = ggcVar.k;
        CharSequence charSequence = ggcVar.m;
        CharSequence charSequence2 = ggcVar.n;
        CharSequence charSequence3 = ggcVar.o;
        TextView textView = jjaVar.e;
        TextView textView2 = jjaVar.f;
        int i5 = 0;
        if (i2 == 0 && i3 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        jjaVar.n = z2;
        FrameLayout frameLayout = jjaVar.c;
        if (i4 != 0) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        float f2 = 0.0f;
        if (i4 == 0) {
            f = am.M(2.0f);
        } else {
            f = 0.0f;
        }
        textView.setTranslationX(f);
        if (i4 == 0) {
            f2 = am.M(2.0f);
        }
        textView2.setTranslationX(f2);
        jjaVar.b.b(i2, i3);
        jjaVar.d.setImageResource(i4);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        jjaVar.r = !isEmpty;
        if (isEmpty) {
            i5 = 8;
        }
        textView2.setVisibility(i5);
        textView2.setText(charSequence2);
        jjaVar.setValue(charSequence3);
        jjaVar.updateColors();
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new jja(context, ewbVar);
    }
}
