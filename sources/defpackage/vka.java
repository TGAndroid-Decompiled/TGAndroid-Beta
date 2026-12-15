package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class vka extends fic {
    static {
        fic.h(new fic());
    }

    public static gic i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        gic M = gic.M(vka.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        boolean z2;
        int i;
        float f;
        long j = gicVar.C;
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        wka wkaVar = (wka) view;
        int i4 = gicVar.k;
        CharSequence charSequence = gicVar.m;
        CharSequence charSequence2 = gicVar.n;
        CharSequence charSequence3 = gicVar.o;
        TextView textView = wkaVar.e;
        TextView textView2 = wkaVar.f;
        int i5 = 0;
        if (i2 == 0 && i3 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        wkaVar.n = z2;
        FrameLayout frameLayout = wkaVar.c;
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
        wkaVar.b.b(i2, i3);
        wkaVar.d.setImageResource(i4);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        wkaVar.r = !isEmpty;
        if (isEmpty) {
            i5 = 8;
        }
        textView2.setVisibility(i5);
        textView2.setText(charSequence2);
        wkaVar.setValue(charSequence3);
        wkaVar.updateColors();
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new wka(context, yxbVar);
    }
}
