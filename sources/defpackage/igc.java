package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class igc extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        float f;
        jgc jgcVar = (jgc) view;
        int i = hdcVar.k;
        CharSequence charSequence = hdcVar.m;
        CharSequence charSequence2 = hdcVar.n;
        boolean z2 = hdcVar.r;
        boolean z3 = hdcVar.s;
        int i2 = hdcVar.A;
        TextView textView = jgcVar.e;
        jgcVar.h = z2;
        jgcVar.n = z3;
        jgcVar.b.setImageResource(i);
        ImageView imageView = jgcVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        jgcVar.d.setText(charSequence);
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
        int M = gl.M(f);
        jgcVar.c.setPadding(0, M, 0, M);
        jgcVar.updateColors();
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new jgc(context, atbVar);
    }
}
