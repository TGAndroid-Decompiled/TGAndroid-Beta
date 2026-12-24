package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class eoc extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        float f;
        foc focVar = (foc) view;
        int i = ykcVar.k;
        CharSequence charSequence = ykcVar.m;
        CharSequence charSequence2 = ykcVar.n;
        boolean z2 = ykcVar.r;
        boolean z3 = ykcVar.s;
        int i2 = ykcVar.A;
        TextView textView = focVar.e;
        focVar.h = z2;
        focVar.n = z3;
        focVar.b.setImageResource(i);
        ImageView imageView = focVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        focVar.d.setText(charSequence);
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
        int M = bm.M(f);
        focVar.c.setPadding(0, M, 0, M);
        focVar.updateColors();
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new foc(context, k0cVar);
    }
}
