package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class jlc extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        float f;
        klc klcVar = (klc) view;
        int i = gicVar.k;
        CharSequence charSequence = gicVar.m;
        CharSequence charSequence2 = gicVar.n;
        boolean z2 = gicVar.r;
        boolean z3 = gicVar.s;
        int i2 = gicVar.A;
        TextView textView = klcVar.e;
        klcVar.h = z2;
        klcVar.n = z3;
        klcVar.b.setImageResource(i);
        ImageView imageView = klcVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        klcVar.d.setText(charSequence);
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
        klcVar.c.setPadding(0, M, 0, M);
        klcVar.updateColors();
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new klc(context, yxbVar);
    }
}
