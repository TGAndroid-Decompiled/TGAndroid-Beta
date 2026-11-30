package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ifa extends zbc {
    static {
        zbc.h(new zbc());
    }

    public static acc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        acc K = acc.K(ifa.class);
        K.d = i;
        K.k = i4;
        K.m = charSequence;
        K.n = charSequence2;
        K.o = charSequence3;
        K.C = (i3 << 32) | (i2 & 4294967295L);
        return K;
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        boolean z2;
        int i;
        float f;
        long j = accVar.C;
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        jfa jfaVar = (jfa) view;
        int i4 = accVar.k;
        CharSequence charSequence = accVar.m;
        CharSequence charSequence2 = accVar.n;
        CharSequence charSequence3 = accVar.o;
        TextView textView = jfaVar.e;
        TextView textView2 = jfaVar.f;
        int i5 = 0;
        if (i2 == 0 && i3 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        jfaVar.n = z2;
        FrameLayout frameLayout = jfaVar.c;
        if (i4 != 0) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        float f2 = 0.0f;
        if (i4 == 0) {
            f = hl.M(2.0f);
        } else {
            f = 0.0f;
        }
        textView.setTranslationX(f);
        if (i4 == 0) {
            f2 = hl.M(2.0f);
        }
        textView2.setTranslationX(f2);
        jfaVar.b.b(i2, i3);
        jfaVar.d.setImageResource(i4);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        jfaVar.r = !isEmpty;
        if (isEmpty) {
            i5 = 8;
        }
        textView2.setVisibility(i5);
        textView2.setText(charSequence2);
        jfaVar.setValue(charSequence3);
        jfaVar.updateColors();
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new jfa(context, trbVar);
    }
}
