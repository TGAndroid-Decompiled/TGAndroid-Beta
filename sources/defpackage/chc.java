package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class chc extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        float f;
        dhc dhcVar = (dhc) view;
        int i = becVar.k;
        CharSequence charSequence = becVar.m;
        CharSequence charSequence2 = becVar.n;
        boolean z2 = becVar.r;
        boolean z3 = becVar.s;
        int i2 = becVar.A;
        TextView textView = dhcVar.e;
        dhcVar.h = z2;
        dhcVar.n = z3;
        dhcVar.b.setImageResource(i);
        ImageView imageView = dhcVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        dhcVar.d.setText(charSequence);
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
        int M = ol.M(f);
        dhcVar.c.setPadding(0, M, 0, M);
        dhcVar.updateColors();
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new dhc(context, rtbVar);
    }
}
