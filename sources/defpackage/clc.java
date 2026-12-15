package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class clc extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        float f;
        dlc dlcVar = (dlc) view;
        int i = zhcVar.k;
        CharSequence charSequence = zhcVar.m;
        CharSequence charSequence2 = zhcVar.n;
        boolean z2 = zhcVar.r;
        boolean z3 = zhcVar.s;
        int i2 = zhcVar.A;
        TextView textView = dlcVar.e;
        dlcVar.h = z2;
        dlcVar.n = z3;
        dlcVar.b.setImageResource(i);
        ImageView imageView = dlcVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        dlcVar.d.setText(charSequence);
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
        dlcVar.c.setPadding(0, M, 0, M);
        dlcVar.updateColors();
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new dlc(context, rxbVar);
    }
}
