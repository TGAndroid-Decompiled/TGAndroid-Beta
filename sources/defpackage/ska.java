package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ska extends yhc {
    static {
        yhc.h(new yhc());
    }

    public static zhc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        zhc M = zhc.M(ska.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        boolean z2;
        int i;
        float f;
        long j = zhcVar.C;
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        tka tkaVar = (tka) view;
        int i4 = zhcVar.k;
        CharSequence charSequence = zhcVar.m;
        CharSequence charSequence2 = zhcVar.n;
        CharSequence charSequence3 = zhcVar.o;
        TextView textView = tkaVar.e;
        TextView textView2 = tkaVar.f;
        int i5 = 0;
        if (i2 == 0 && i3 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        tkaVar.n = z2;
        FrameLayout frameLayout = tkaVar.c;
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
        tkaVar.b.b(i2, i3);
        tkaVar.d.setImageResource(i4);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        tkaVar.r = !isEmpty;
        if (isEmpty) {
            i5 = 8;
        }
        textView2.setVisibility(i5);
        textView2.setText(charSequence2);
        tkaVar.setValue(charSequence3);
        tkaVar.updateColors();
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new tka(context, rxbVar);
    }
}
