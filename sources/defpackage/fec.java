package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class fec extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        float f;
        gec gecVar = (gec) view;
        int i = ebcVar.k;
        CharSequence charSequence = ebcVar.m;
        CharSequence charSequence2 = ebcVar.n;
        boolean z2 = ebcVar.r;
        boolean z3 = ebcVar.s;
        int i2 = ebcVar.A;
        TextView textView = gecVar.e;
        gecVar.h = z2;
        gecVar.n = z3;
        gecVar.b.setImageResource(i);
        ImageView imageView = gecVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        gecVar.d.setText(charSequence);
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
        int L = hm.L(f);
        gecVar.c.setPadding(0, L, 0, L);
        gecVar.updateColors();
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new gec(context, wqbVar);
    }
}
