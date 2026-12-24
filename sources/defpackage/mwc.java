package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class mwc extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        float f;
        nwc nwcVar = (nwc) view;
        int i = htcVar.k;
        CharSequence charSequence = htcVar.m;
        CharSequence charSequence2 = htcVar.n;
        boolean z2 = htcVar.r;
        boolean z3 = htcVar.s;
        int i2 = htcVar.A;
        TextView textView = nwcVar.e;
        nwcVar.h = z2;
        nwcVar.n = z3;
        nwcVar.b.setImageResource(i);
        ImageView imageView = nwcVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        nwcVar.d.setText(charSequence);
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
        int M = cn.M(f);
        nwcVar.c.setPadding(0, M, 0, M);
        nwcVar.updateColors();
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new nwc(context, h8cVar);
    }
}
