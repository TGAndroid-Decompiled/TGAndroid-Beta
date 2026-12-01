package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class ggc extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        float f;
        hgc hgcVar = (hgc) view;
        int i = fdcVar.k;
        CharSequence charSequence = fdcVar.m;
        CharSequence charSequence2 = fdcVar.n;
        boolean z2 = fdcVar.r;
        boolean z3 = fdcVar.s;
        int i2 = fdcVar.A;
        TextView textView = hgcVar.e;
        hgcVar.h = z2;
        hgcVar.n = z3;
        hgcVar.b.setImageResource(i);
        ImageView imageView = hgcVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        hgcVar.d.setText(charSequence);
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
        hgcVar.c.setPadding(0, M, 0, M);
        hgcVar.updateColors();
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new hgc(context, ysbVar);
    }
}
