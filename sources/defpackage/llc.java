package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class llc extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        float f;
        mlc mlcVar = (mlc) view;
        int i = iicVar.k;
        CharSequence charSequence = iicVar.m;
        CharSequence charSequence2 = iicVar.n;
        boolean z2 = iicVar.r;
        boolean z3 = iicVar.s;
        int i2 = iicVar.A;
        TextView textView = mlcVar.e;
        mlcVar.h = z2;
        mlcVar.n = z3;
        mlcVar.b.setImageResource(i);
        ImageView imageView = mlcVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        mlcVar.d.setText(charSequence);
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
        mlcVar.c.setPadding(0, M, 0, M);
        mlcVar.updateColors();
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new mlc(context, aybVar);
    }
}
