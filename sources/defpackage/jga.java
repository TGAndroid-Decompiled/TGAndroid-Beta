package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class jga extends bdc {
    static {
        bdc.h(new bdc());
    }

    public static cdc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        cdc K = cdc.K(jga.class);
        K.d = i;
        K.k = i4;
        K.m = charSequence;
        K.n = charSequence2;
        K.o = charSequence3;
        K.C = (i3 << 32) | (i2 & 4294967295L);
        return K;
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        boolean z2;
        int i;
        float f;
        long j = cdcVar.C;
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        kga kgaVar = (kga) view;
        int i4 = cdcVar.k;
        CharSequence charSequence = cdcVar.m;
        CharSequence charSequence2 = cdcVar.n;
        CharSequence charSequence3 = cdcVar.o;
        TextView textView = kgaVar.e;
        TextView textView2 = kgaVar.f;
        int i5 = 0;
        if (i2 == 0 && i3 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        kgaVar.n = z2;
        FrameLayout frameLayout = kgaVar.c;
        if (i4 != 0) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        float f2 = 0.0f;
        if (i4 == 0) {
            f = gl.M(2.0f);
        } else {
            f = 0.0f;
        }
        textView.setTranslationX(f);
        if (i4 == 0) {
            f2 = gl.M(2.0f);
        }
        textView2.setTranslationX(f2);
        kgaVar.b.b(i2, i3);
        kgaVar.d.setImageResource(i4);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        kgaVar.r = !isEmpty;
        if (isEmpty) {
            i5 = 8;
        }
        textView2.setVisibility(i5);
        textView2.setText(charSequence2);
        kgaVar.setValue(charSequence3);
        kgaVar.updateColors();
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new kga(context, vsbVar);
    }
}
