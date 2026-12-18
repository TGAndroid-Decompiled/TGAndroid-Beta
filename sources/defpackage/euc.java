package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class euc extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        float f;
        fuc fucVar = (fuc) view;
        int i = zqcVar.k;
        CharSequence charSequence = zqcVar.m;
        CharSequence charSequence2 = zqcVar.n;
        boolean z2 = zqcVar.r;
        boolean z3 = zqcVar.s;
        int i2 = zqcVar.A;
        TextView textView = fucVar.e;
        fucVar.h = z2;
        fucVar.n = z3;
        fucVar.b.setImageResource(i);
        ImageView imageView = fucVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        fucVar.d.setText(charSequence);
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
        int M = cm.M(f);
        fucVar.c.setPadding(0, M, 0, M);
        fucVar.updateColors();
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new fuc(context, f6cVar);
    }
}
