package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class udc extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        float f;
        vdc vdcVar = (vdc) view;
        int i = tacVar.k;
        CharSequence charSequence = tacVar.m;
        CharSequence charSequence2 = tacVar.n;
        boolean z2 = tacVar.r;
        boolean z3 = tacVar.s;
        int i2 = tacVar.A;
        TextView textView = vdcVar.e;
        vdcVar.h = z2;
        vdcVar.n = z3;
        vdcVar.b.setImageResource(i);
        ImageView imageView = vdcVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        vdcVar.d.setText(charSequence);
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
        vdcVar.c.setPadding(0, M, 0, M);
        vdcVar.updateColors();
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new vdc(context, kqbVar);
    }
}
