package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class bha extends aec {
    static {
        aec.h(new aec());
    }

    public static bec i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        bec L = bec.L(bha.class);
        L.d = i;
        L.k = i4;
        L.m = charSequence;
        L.n = charSequence2;
        L.o = charSequence3;
        L.C = (i3 << 32) | (i2 & 4294967295L);
        return L;
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        boolean z2;
        int i;
        float f;
        long j = becVar.C;
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        cha chaVar = (cha) view;
        int i4 = becVar.k;
        CharSequence charSequence = becVar.m;
        CharSequence charSequence2 = becVar.n;
        CharSequence charSequence3 = becVar.o;
        TextView textView = chaVar.e;
        TextView textView2 = chaVar.f;
        int i5 = 0;
        if (i2 == 0 && i3 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        chaVar.n = z2;
        FrameLayout frameLayout = chaVar.c;
        if (i4 != 0) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        float f2 = 0.0f;
        if (i4 == 0) {
            f = ol.M(2.0f);
        } else {
            f = 0.0f;
        }
        textView.setTranslationX(f);
        if (i4 == 0) {
            f2 = ol.M(2.0f);
        }
        textView2.setTranslationX(f2);
        chaVar.b.b(i2, i3);
        chaVar.d.setImageResource(i4);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        chaVar.r = !isEmpty;
        if (isEmpty) {
            i5 = 8;
        }
        textView2.setVisibility(i5);
        textView2.setText(charSequence2);
        chaVar.setValue(charSequence3);
        chaVar.updateColors();
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new cha(context, rtbVar);
    }
}
