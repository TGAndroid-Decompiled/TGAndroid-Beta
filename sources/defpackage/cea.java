package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class cea extends sac {
    static {
        sac.h(new sac());
    }

    public static tac i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        tac K = tac.K(cea.class);
        K.d = i;
        K.k = i4;
        K.m = charSequence;
        K.n = charSequence2;
        K.o = charSequence3;
        K.C = (i3 << 32) | (i2 & 4294967295L);
        return K;
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        boolean z2;
        int i;
        float f;
        long j = tacVar.C;
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        dea deaVar = (dea) view;
        int i4 = tacVar.k;
        CharSequence charSequence = tacVar.m;
        CharSequence charSequence2 = tacVar.n;
        CharSequence charSequence3 = tacVar.o;
        TextView textView = deaVar.e;
        TextView textView2 = deaVar.f;
        int i5 = 0;
        if (i2 == 0 && i3 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        deaVar.n = z2;
        FrameLayout frameLayout = deaVar.c;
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
        deaVar.b.b(i2, i3);
        deaVar.d.setImageResource(i4);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        deaVar.r = !isEmpty;
        if (isEmpty) {
            i5 = 8;
        }
        textView2.setVisibility(i5);
        textView2.setText(charSequence2);
        deaVar.setValue(charSequence3);
        deaVar.updateColors();
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new dea(context, kqbVar);
    }
}
