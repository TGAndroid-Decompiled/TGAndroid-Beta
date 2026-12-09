package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class pja extends rgc {
    static {
        rgc.h(new rgc());
    }

    public static sgc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        sgc L = sgc.L(pja.class);
        L.d = i;
        L.k = i4;
        L.m = charSequence;
        L.n = charSequence2;
        L.o = charSequence3;
        L.C = (i3 << 32) | (i2 & 4294967295L);
        return L;
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        boolean z2;
        int i;
        float f;
        long j = sgcVar.C;
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        qja qjaVar = (qja) view;
        int i4 = sgcVar.k;
        CharSequence charSequence = sgcVar.m;
        CharSequence charSequence2 = sgcVar.n;
        CharSequence charSequence3 = sgcVar.o;
        TextView textView = qjaVar.e;
        TextView textView2 = qjaVar.f;
        int i5 = 0;
        if (i2 == 0 && i3 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        qjaVar.n = z2;
        FrameLayout frameLayout = qjaVar.c;
        if (i4 != 0) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        float f2 = 0.0f;
        if (i4 == 0) {
            f = bm.M(2.0f);
        } else {
            f = 0.0f;
        }
        textView.setTranslationX(f);
        if (i4 == 0) {
            f2 = bm.M(2.0f);
        }
        textView2.setTranslationX(f2);
        qjaVar.b.b(i2, i3);
        qjaVar.d.setImageResource(i4);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        qjaVar.r = !isEmpty;
        if (isEmpty) {
            i5 = 8;
        }
        textView2.setVisibility(i5);
        textView2.setText(charSequence2);
        qjaVar.setValue(charSequence3);
        qjaVar.updateColors();
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new qja(context, iwbVar);
    }
}
