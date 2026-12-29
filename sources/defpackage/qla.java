package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class qla extends u6f {
    static {
        u6f.h(new u6f());
    }

    public static v6f i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        v6f M = v6f.M(qla.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        boolean z2;
        int i;
        float f;
        long j = v6fVar.C;
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        rla rlaVar = (rla) view;
        int i4 = v6fVar.k;
        CharSequence charSequence = v6fVar.m;
        CharSequence charSequence2 = v6fVar.n;
        CharSequence charSequence3 = v6fVar.o;
        TextView textView = rlaVar.e;
        TextView textView2 = rlaVar.f;
        int i5 = 0;
        if (i2 == 0 && i3 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        rlaVar.n = z2;
        FrameLayout frameLayout = rlaVar.c;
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
        rlaVar.b.b(i2, i3);
        rlaVar.d.setImageResource(i4);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        rlaVar.r = !isEmpty;
        if (isEmpty) {
            i5 = 8;
        }
        textView2.setVisibility(i5);
        textView2.setText(charSequence2);
        rlaVar.setValue(charSequence3);
        rlaVar.updateColors();
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new rla(context, uleVar);
    }
}
