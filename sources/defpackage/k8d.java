package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
public final class k8d extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        l8d l8dVar = (l8d) view;
        CharSequence charSequence = iicVar.o;
        String str = (String) iicVar.m;
        long j = iicVar.C;
        ImageView imageView = l8dVar.a;
        l8dVar.b.setText(charSequence);
        ny0 ny0Var = l8dVar.c;
        ny0Var.setText(str);
        if (TextUtils.isEmpty(charSequence)) {
            ny0Var.setTranslationY(-bm.M(14.0f));
            ny0Var.setScaleX(1.3f);
            ny0Var.setScaleY(1.3f);
        } else {
            ny0Var.setTranslationY(0.0f);
            ny0Var.setScaleX(1.0f);
            ny0Var.setScaleY(1.0f);
        }
        l8dVar.e = str;
        if (TextUtils.isEmpty(charSequence)) {
            if (!str.isEmpty() && !TextUtils.isEmpty(str)) {
                charSequence = str;
            } else {
                charSequence = "";
            }
        }
        String charSequence2 = charSequence.toString();
        qm qmVar = l8dVar.d;
        if (qmVar != null) {
            qmVar.o(imageView);
            l8dVar.d = null;
        }
        l8dVar.h = null;
        if (j != 0) {
            qm m = qm.m(glc.t0, j, null, 1);
            l8dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(l8dVar.d);
        } else {
            ShapeDrawable Y = eyb.Y(bm.M(6.0f), eyb.p1(0.1f, eyb.v0(null, eyb.A6, false)));
            l8dVar.h = Y;
            lp2 lp2Var = new lp2(Y, new um5(charSequence2));
            int M = bm.M(28.0f);
            int M2 = bm.M(28.0f);
            lp2Var.h = M;
            lp2Var.n = M2;
            imageView.setImageDrawable(lp2Var);
        }
        l8dVar.f = z;
        l8dVar.invalidate();
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new l8d(context);
    }
}
