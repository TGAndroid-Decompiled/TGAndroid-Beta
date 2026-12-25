package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
public final class dvc extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        float f;
        evc evcVar = (evc) view;
        int i = yrcVar.k;
        CharSequence charSequence = yrcVar.m;
        CharSequence charSequence2 = yrcVar.n;
        boolean z2 = yrcVar.r;
        boolean z3 = yrcVar.s;
        int i2 = yrcVar.A;
        TextView textView = evcVar.e;
        evcVar.h = z2;
        evcVar.n = z3;
        evcVar.b.setImageResource(i);
        ImageView imageView = evcVar.f;
        int i3 = 8;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        evcVar.d.setText(charSequence);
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
        evcVar.c.setPadding(0, M, 0, M);
        evcVar.updateColors();
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new evc(context, z6cVar);
    }
}
