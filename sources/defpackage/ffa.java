package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ffa extends zef {
    static {
        zef.h(new zef());
    }

    public static aff i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        aff M = aff.M(ffa.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        boolean z2;
        int i;
        float f;
        long j = affVar.C;
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        gfa gfaVar = (gfa) view;
        int i4 = affVar.k;
        CharSequence charSequence = affVar.m;
        CharSequence charSequence2 = affVar.n;
        CharSequence charSequence3 = affVar.o;
        TextView textView = gfaVar.e;
        TextView textView2 = gfaVar.f;
        int i5 = 0;
        if (i2 == 0 && i3 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        gfaVar.n = z2;
        FrameLayout frameLayout = gfaVar.c;
        if (i4 != 0) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        float f2 = 0.0f;
        if (i4 == 0) {
            f = pm.M(2.0f);
        } else {
            f = 0.0f;
        }
        textView.setTranslationX(f);
        if (i4 == 0) {
            f2 = pm.M(2.0f);
        }
        textView2.setTranslationX(f2);
        gfaVar.b.b(i2, i3);
        gfaVar.d.setImageResource(i4);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        gfaVar.r = !isEmpty;
        if (isEmpty) {
            i5 = 8;
        }
        textView2.setVisibility(i5);
        textView2.setText(charSequence2);
        gfaVar.setValue(charSequence3);
        gfaVar.updateColors();
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new gfa(context, wueVar);
    }
}
