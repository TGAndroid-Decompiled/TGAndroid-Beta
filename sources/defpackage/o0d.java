package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
public final class o0d extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        p0d p0dVar = (p0d) view;
        CharSequence charSequence = ebcVar.o;
        String str = (String) ebcVar.m;
        long j = ebcVar.C;
        ImageView imageView = p0dVar.a;
        p0dVar.b.setText(charSequence);
        ey0 ey0Var = p0dVar.c;
        ey0Var.setText(str);
        if (TextUtils.isEmpty(charSequence)) {
            ey0Var.setTranslationY(-hm.L(14.0f));
            ey0Var.setScaleX(1.3f);
            ey0Var.setScaleY(1.3f);
        } else {
            ey0Var.setTranslationY(0.0f);
            ey0Var.setScaleX(1.0f);
            ey0Var.setScaleY(1.0f);
        }
        p0dVar.e = str;
        if (TextUtils.isEmpty(charSequence)) {
            if (!str.isEmpty() && !TextUtils.isEmpty(str)) {
                charSequence = str;
            } else {
                charSequence = "";
            }
        }
        String charSequence2 = charSequence.toString();
        wm wmVar = p0dVar.d;
        if (wmVar != null) {
            wmVar.o(imageView);
            p0dVar.d = null;
        }
        p0dVar.h = null;
        if (j != 0) {
            wm m = wm.m(aec.t0, j, null, 1);
            p0dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(p0dVar.d);
        } else {
            ShapeDrawable b0 = brb.b0(hm.L(6.0f), brb.p1(0.1f, brb.w0(null, brb.G6, false)));
            p0dVar.h = b0;
            go2 go2Var = new go2(b0, new di5(charSequence2));
            int L = hm.L(28.0f);
            int L2 = hm.L(28.0f);
            go2Var.h = L;
            go2Var.n = L2;
            imageView.setImageDrawable(go2Var);
        }
        p0dVar.f = z;
        p0dVar.invalidate();
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new p0d(context);
    }
}
