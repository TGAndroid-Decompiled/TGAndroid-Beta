package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class jjc extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        float f;
        kjc kjcVar = (kjc) view;
        int i = ggcVar.k;
        CharSequence charSequence = ggcVar.m;
        CharSequence charSequence2 = ggcVar.n;
        boolean z2 = ggcVar.r;
        boolean z3 = ggcVar.s;
        int i2 = ggcVar.A;
        TextView textView = kjcVar.e;
        kjcVar.h = z2;
        kjcVar.n = z3;
        kjcVar.b.setImageResource(i);
        ImageView imageView = kjcVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        kjcVar.d.setText(charSequence);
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
        int M = am.M(f);
        kjcVar.c.setPadding(0, M, 0, M);
        kjcVar.updateColors();
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new kjc(context, ewbVar);
    }
}
