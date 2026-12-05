package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class sic extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        float f;
        tic ticVar = (tic) view;
        int i = rfcVar.k;
        CharSequence charSequence = rfcVar.m;
        CharSequence charSequence2 = rfcVar.n;
        boolean z2 = rfcVar.r;
        boolean z3 = rfcVar.s;
        int i2 = rfcVar.A;
        TextView textView = ticVar.e;
        ticVar.h = z2;
        ticVar.n = z3;
        ticVar.b.setImageResource(i);
        ImageView imageView = ticVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        ticVar.d.setText(charSequence);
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
        int M = pl.M(f);
        ticVar.c.setPadding(0, M, 0, M);
        ticVar.updateColors();
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new tic(context, hvbVar);
    }
}
