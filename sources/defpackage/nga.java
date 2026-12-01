package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class nga extends gdc {
    static {
        gdc.h(new gdc());
    }

    public static hdc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        hdc L = hdc.L(nga.class);
        L.d = i;
        L.k = i4;
        L.m = charSequence;
        L.n = charSequence2;
        L.o = charSequence3;
        L.C = (i3 << 32) | (i2 & 4294967295L);
        return L;
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        boolean z2;
        int i;
        float f;
        long j = hdcVar.C;
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        oga ogaVar = (oga) view;
        int i4 = hdcVar.k;
        CharSequence charSequence = hdcVar.m;
        CharSequence charSequence2 = hdcVar.n;
        CharSequence charSequence3 = hdcVar.o;
        TextView textView = ogaVar.e;
        TextView textView2 = ogaVar.f;
        int i5 = 0;
        if (i2 == 0 && i3 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        ogaVar.n = z2;
        FrameLayout frameLayout = ogaVar.c;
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
        ogaVar.b.b(i2, i3);
        ogaVar.d.setImageResource(i4);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        ogaVar.r = !isEmpty;
        if (isEmpty) {
            i5 = 8;
        }
        textView2.setVisibility(i5);
        textView2.setText(charSequence2);
        ogaVar.setValue(charSequence3);
        ogaVar.updateColors();
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new oga(context, atbVar);
    }
}
