package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class vja extends c3f {
    static {
        c3f.h(new c3f());
    }

    public static d3f i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        d3f M = d3f.M(vja.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        boolean z2;
        int i;
        float f;
        long j = d3fVar.C;
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        wja wjaVar = (wja) view;
        int i4 = d3fVar.k;
        CharSequence charSequence = d3fVar.m;
        CharSequence charSequence2 = d3fVar.n;
        CharSequence charSequence3 = d3fVar.o;
        TextView textView = wjaVar.e;
        TextView textView2 = wjaVar.f;
        int i5 = 0;
        if (i2 == 0 && i3 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        wjaVar.n = z2;
        FrameLayout frameLayout = wjaVar.c;
        if (i4 != 0) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        float f2 = 0.0f;
        if (i4 == 0) {
            f = nm.M(2.0f);
        } else {
            f = 0.0f;
        }
        textView.setTranslationX(f);
        if (i4 == 0) {
            f2 = nm.M(2.0f);
        }
        textView2.setTranslationX(f2);
        wjaVar.b.b(i2, i3);
        wjaVar.d.setImageResource(i4);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        wjaVar.r = !isEmpty;
        if (isEmpty) {
            i5 = 8;
        }
        textView2.setVisibility(i5);
        textView2.setText(charSequence2);
        wjaVar.setValue(charSequence3);
        wjaVar.updateColors();
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new wja(context, wieVar);
    }
}
