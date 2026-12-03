package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class dhc extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        float f;
        ehc ehcVar = (ehc) view;
        int i = cecVar.k;
        CharSequence charSequence = cecVar.m;
        CharSequence charSequence2 = cecVar.n;
        boolean z2 = cecVar.r;
        boolean z3 = cecVar.s;
        int i2 = cecVar.A;
        TextView textView = ehcVar.e;
        ehcVar.h = z2;
        ehcVar.n = z3;
        ehcVar.b.setImageResource(i);
        ImageView imageView = ehcVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        ehcVar.d.setText(charSequence);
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
        ehcVar.c.setPadding(0, M, 0, M);
        ehcVar.updateColors();
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new ehc(context, stbVar);
    }
}
