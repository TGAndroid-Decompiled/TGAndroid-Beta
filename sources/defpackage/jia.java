package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class jia extends qfc {
    static {
        qfc.h(new qfc());
    }

    public static rfc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        rfc L = rfc.L(jia.class);
        L.d = i;
        L.k = i4;
        L.m = charSequence;
        L.n = charSequence2;
        L.o = charSequence3;
        L.C = (i3 << 32) | (i2 & 4294967295L);
        return L;
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        boolean z2;
        int i;
        float f;
        long j = rfcVar.C;
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        kia kiaVar = (kia) view;
        int i4 = rfcVar.k;
        CharSequence charSequence = rfcVar.m;
        CharSequence charSequence2 = rfcVar.n;
        CharSequence charSequence3 = rfcVar.o;
        TextView textView = kiaVar.e;
        TextView textView2 = kiaVar.f;
        int i5 = 0;
        if (i2 == 0 && i3 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        kiaVar.n = z2;
        FrameLayout frameLayout = kiaVar.c;
        if (i4 != 0) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        float f2 = 0.0f;
        if (i4 == 0) {
            f = pl.M(2.0f);
        } else {
            f = 0.0f;
        }
        textView.setTranslationX(f);
        if (i4 == 0) {
            f2 = pl.M(2.0f);
        }
        textView2.setTranslationX(f2);
        kiaVar.b.b(i2, i3);
        kiaVar.d.setImageResource(i4);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        kiaVar.r = !isEmpty;
        if (isEmpty) {
            i5 = 8;
        }
        textView2.setVisibility(i5);
        textView2.setText(charSequence2);
        kiaVar.setValue(charSequence3);
        kiaVar.updateColors();
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new kia(context, hvbVar);
    }
}
