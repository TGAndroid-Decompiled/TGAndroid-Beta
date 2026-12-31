package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class dif extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        float f;
        eif eifVar = (eif) view;
        int i = affVar.k;
        CharSequence charSequence = affVar.m;
        CharSequence charSequence2 = affVar.n;
        boolean z2 = affVar.r;
        boolean z3 = affVar.s;
        int i2 = affVar.A;
        TextView textView = eifVar.e;
        eifVar.h = z2;
        eifVar.n = z3;
        eifVar.b.setImageResource(i);
        ImageView imageView = eifVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        eifVar.d.setText(charSequence);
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
        int M = pm.M(f);
        eifVar.c.setPadding(0, M, 0, M);
        eifVar.updateColors();
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new eif(context, wueVar);
    }
}
