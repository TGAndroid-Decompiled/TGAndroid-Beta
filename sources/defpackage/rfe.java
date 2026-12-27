package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class rfe extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        float f;
        sfe sfeVar = (sfe) view;
        int i = lceVar.k;
        CharSequence charSequence = lceVar.m;
        CharSequence charSequence2 = lceVar.n;
        boolean z2 = lceVar.r;
        boolean z3 = lceVar.s;
        int i2 = lceVar.A;
        TextView textView = sfeVar.e;
        sfeVar.h = z2;
        sfeVar.n = z3;
        sfeVar.b.setImageResource(i);
        ImageView imageView = sfeVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        sfeVar.d.setText(charSequence);
        textView.setText(charSequence2);
        if (!TextUtils.isEmpty(charSequence2)) {
            i3 = 0;
        }
        textView.setVisibility(i3);
        if (TextUtils.isEmpty(charSequence2)) {
            f = 15.0f;
        } else {
            f = 10.0f;
        }
        int M = an.M(f);
        sfeVar.c.setPadding(0, M, 0, M);
        sfeVar.updateColors();
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new sfe(context, krdVar);
    }
}
