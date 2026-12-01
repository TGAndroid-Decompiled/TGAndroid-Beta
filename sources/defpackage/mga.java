package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class mga extends edc {
    static {
        edc.h(new edc());
    }

    public static fdc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        fdc L = fdc.L(mga.class);
        L.d = i;
        L.k = i4;
        L.m = charSequence;
        L.n = charSequence2;
        L.o = charSequence3;
        L.C = (i3 << 32) | (i2 & 4294967295L);
        return L;
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        boolean z2;
        int i;
        float f;
        long j = fdcVar.C;
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        nga ngaVar = (nga) view;
        int i4 = fdcVar.k;
        CharSequence charSequence = fdcVar.m;
        CharSequence charSequence2 = fdcVar.n;
        CharSequence charSequence3 = fdcVar.o;
        TextView textView = ngaVar.e;
        TextView textView2 = ngaVar.f;
        int i5 = 0;
        if (i2 == 0 && i3 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        ngaVar.n = z2;
        FrameLayout frameLayout = ngaVar.c;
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
        ngaVar.b.b(i2, i3);
        ngaVar.d.setImageResource(i4);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        ngaVar.r = !isEmpty;
        if (isEmpty) {
            i5 = 8;
        }
        textView2.setVisibility(i5);
        textView2.setText(charSequence2);
        ngaVar.setValue(charSequence3);
        ngaVar.updateColors();
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new nga(context, ysbVar);
    }
}
