package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class bfc extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        float f;
        cfc cfcVar = (cfc) view;
        int i = accVar.k;
        CharSequence charSequence = accVar.m;
        CharSequence charSequence2 = accVar.n;
        boolean z2 = accVar.r;
        boolean z3 = accVar.s;
        int i2 = accVar.A;
        TextView textView = cfcVar.e;
        cfcVar.h = z2;
        cfcVar.n = z3;
        cfcVar.b.setImageResource(i);
        ImageView imageView = cfcVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        cfcVar.d.setText(charSequence);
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
        int M = hl.M(f);
        cfcVar.c.setPadding(0, M, 0, M);
        cfcVar.updateColors();
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new cfc(context, trbVar);
    }
}
