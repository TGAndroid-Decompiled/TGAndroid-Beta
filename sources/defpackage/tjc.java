package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class tjc extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        float f;
        ujc ujcVar = (ujc) view;
        int i = sgcVar.k;
        CharSequence charSequence = sgcVar.m;
        CharSequence charSequence2 = sgcVar.n;
        boolean z2 = sgcVar.r;
        boolean z3 = sgcVar.s;
        int i2 = sgcVar.A;
        TextView textView = ujcVar.e;
        ujcVar.h = z2;
        ujcVar.n = z3;
        ujcVar.b.setImageResource(i);
        ImageView imageView = ujcVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        ujcVar.d.setText(charSequence);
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
        ujcVar.c.setPadding(0, M, 0, M);
        ujcVar.updateColors();
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new ujc(context, iwbVar);
    }
}
