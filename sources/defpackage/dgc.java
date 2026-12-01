package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class dgc extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        float f;
        egc egcVar = (egc) view;
        int i = cdcVar.k;
        CharSequence charSequence = cdcVar.m;
        CharSequence charSequence2 = cdcVar.n;
        boolean z2 = cdcVar.r;
        boolean z3 = cdcVar.s;
        int i2 = cdcVar.A;
        TextView textView = egcVar.e;
        egcVar.h = z2;
        egcVar.n = z3;
        egcVar.b.setImageResource(i);
        ImageView imageView = egcVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        egcVar.d.setText(charSequence);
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
        egcVar.c.setPadding(0, M, 0, M);
        egcVar.updateColors();
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new egc(context, vsbVar);
    }
}
