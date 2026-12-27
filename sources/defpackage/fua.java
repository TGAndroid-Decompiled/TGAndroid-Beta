package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class fua extends kce {
    static {
        kce.h(new kce());
    }

    public static lce i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        lce M = lce.M(fua.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        boolean z2;
        int i;
        float f;
        long j = lceVar.C;
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        gua guaVar = (gua) view;
        int i4 = lceVar.k;
        CharSequence charSequence = lceVar.m;
        CharSequence charSequence2 = lceVar.n;
        CharSequence charSequence3 = lceVar.o;
        TextView textView = guaVar.e;
        TextView textView2 = guaVar.f;
        int i5 = 0;
        if (i2 == 0 && i3 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        guaVar.n = z2;
        FrameLayout frameLayout = guaVar.c;
        if (i4 != 0) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        float f2 = 0.0f;
        if (i4 == 0) {
            f = an.M(2.0f);
        } else {
            f = 0.0f;
        }
        textView.setTranslationX(f);
        if (i4 == 0) {
            f2 = an.M(2.0f);
        }
        textView2.setTranslationX(f2);
        guaVar.b.b(i2, i3);
        guaVar.d.setImageResource(i4);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        guaVar.r = !isEmpty;
        if (isEmpty) {
            i5 = 8;
        }
        textView2.setVisibility(i5);
        textView2.setText(charSequence2);
        guaVar.setValue(charSequence3);
        guaVar.updateColors();
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new gua(context, krdVar);
    }
}
