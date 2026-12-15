package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
public final class h8d extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        i8d i8dVar = (i8d) view;
        CharSequence charSequence = gicVar.o;
        String str = (String) gicVar.m;
        long j = gicVar.C;
        ImageView imageView = i8dVar.a;
        i8dVar.b.setText(charSequence);
        ny0 ny0Var = i8dVar.c;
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
        i8dVar.e = str;
        if (TextUtils.isEmpty(charSequence)) {
            if (!str.isEmpty() && !TextUtils.isEmpty(str)) {
                charSequence = str;
            } else {
                charSequence = "";
            }
        }
        String charSequence2 = charSequence.toString();
        qm qmVar = i8dVar.d;
        if (qmVar != null) {
            qmVar.o(imageView);
            i8dVar.d = null;
        }
        i8dVar.h = null;
        if (j != 0) {
            qm m = qm.m(dlc.t0, j, null, 1);
            i8dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(i8dVar.d);
        } else {
            ShapeDrawable Y = cyb.Y(bm.M(6.0f), cyb.p1(0.1f, cyb.v0(null, cyb.A6, false)));
            i8dVar.h = Y;
            lp2 lp2Var = new lp2(Y, new tm5(charSequence2));
            int M = bm.M(28.0f);
            int M2 = bm.M(28.0f);
            lp2Var.h = M;
            lp2Var.n = M2;
            imageView.setImageDrawable(lp2Var);
        }
        i8dVar.f = z;
        i8dVar.invalidate();
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new i8d(context);
    }
}
