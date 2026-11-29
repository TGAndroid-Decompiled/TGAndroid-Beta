package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class iea extends dbc {
    static {
        dbc.h(new dbc());
    }

    public static ebc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        ebc K = ebc.K(iea.class);
        K.d = i;
        K.k = i4;
        K.m = charSequence;
        K.n = charSequence2;
        K.o = charSequence3;
        K.C = (i3 << 32) | (i2 & 4294967295L);
        return K;
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        boolean z2;
        int i;
        float f;
        long j = ebcVar.C;
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        jea jeaVar = (jea) view;
        int i4 = ebcVar.k;
        CharSequence charSequence = ebcVar.m;
        CharSequence charSequence2 = ebcVar.n;
        CharSequence charSequence3 = ebcVar.o;
        TextView textView = jeaVar.e;
        TextView textView2 = jeaVar.f;
        int i5 = 0;
        if (i2 == 0 && i3 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        jeaVar.n = z2;
        FrameLayout frameLayout = jeaVar.c;
        if (i4 != 0) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        float f2 = 0.0f;
        if (i4 == 0) {
            f = hm.L(2.0f);
        } else {
            f = 0.0f;
        }
        textView.setTranslationX(f);
        if (i4 == 0) {
            f2 = hm.L(2.0f);
        }
        textView2.setTranslationX(f2);
        jeaVar.b.b(i2, i3);
        jeaVar.d.setImageResource(i4);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        jeaVar.r = !isEmpty;
        if (isEmpty) {
            i5 = 8;
        }
        textView2.setVisibility(i5);
        textView2.setText(charSequence2);
        jeaVar.setValue(charSequence3);
        jeaVar.updateColors();
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new jea(context, wqbVar);
    }
}
