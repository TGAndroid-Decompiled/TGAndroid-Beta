package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class g6f extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        float f;
        h6f h6fVar = (h6f) view;
        int i = d3fVar.k;
        CharSequence charSequence = d3fVar.m;
        CharSequence charSequence2 = d3fVar.n;
        boolean z2 = d3fVar.r;
        boolean z3 = d3fVar.s;
        int i2 = d3fVar.A;
        TextView textView = h6fVar.e;
        h6fVar.h = z2;
        h6fVar.n = z3;
        h6fVar.b.setImageResource(i);
        ImageView imageView = h6fVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        h6fVar.d.setText(charSequence);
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
        int M = nm.M(f);
        h6fVar.c.setPadding(0, M, 0, M);
        h6fVar.updateColors();
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new h6f(context, wieVar);
    }
}
