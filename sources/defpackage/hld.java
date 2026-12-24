package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
public final class hld extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ild ildVar = (ild) view;
        CharSequence charSequence = htcVar.o;
        String str = (String) htcVar.m;
        long j = htcVar.C;
        ImageView imageView = ildVar.a;
        ildVar.b.setText(charSequence);
        a01 a01Var = ildVar.c;
        a01Var.setText(str);
        if (TextUtils.isEmpty(charSequence)) {
            a01Var.setTranslationY(-cn.M(14.0f));
            a01Var.setScaleX(1.3f);
            a01Var.setScaleY(1.3f);
        } else {
            a01Var.setTranslationY(0.0f);
            a01Var.setScaleX(1.0f);
            a01Var.setScaleY(1.0f);
        }
        ildVar.e = str;
        if (TextUtils.isEmpty(charSequence)) {
            if (!str.isEmpty() && !TextUtils.isEmpty(str)) {
                charSequence = str;
            } else {
                charSequence = "";
            }
        }
        String charSequence2 = charSequence.toString();
        rn rnVar = ildVar.d;
        if (rnVar != null) {
            rnVar.o(imageView);
            ildVar.d = null;
        }
        ildVar.h = null;
        if (j != 0) {
            rn m = rn.m(hwc.w0, j, null, 1);
            ildVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(ildVar.d);
        } else {
            ShapeDrawable Z = l8c.Z(cn.M(6.0f), l8c.q1(0.1f, l8c.v0(null, l8c.A6, false)));
            ildVar.h = Z;
            sr2 sr2Var = new sr2(Z, new vs5(charSequence2));
            int M = cn.M(28.0f);
            int M2 = cn.M(28.0f);
            sr2Var.h = M;
            sr2Var.n = M2;
            imageView.setImageDrawable(sr2Var);
        }
        ildVar.f = z;
        ildVar.invalidate();
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new ild(context);
    }
}
