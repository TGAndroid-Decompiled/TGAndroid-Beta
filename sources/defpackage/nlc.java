package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class nlc extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        float f;
        olc olcVar = (olc) view;
        int i = kicVar.k;
        CharSequence charSequence = kicVar.m;
        CharSequence charSequence2 = kicVar.n;
        boolean z2 = kicVar.r;
        boolean z3 = kicVar.s;
        int i2 = kicVar.A;
        TextView textView = olcVar.e;
        olcVar.h = z2;
        olcVar.n = z3;
        olcVar.b.setImageResource(i);
        ImageView imageView = olcVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        olcVar.d.setText(charSequence);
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
        olcVar.c.setPadding(0, M, 0, M);
        olcVar.updateColors();
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new olc(context, cybVar);
    }
}
