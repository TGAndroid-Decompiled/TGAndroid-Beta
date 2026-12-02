package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class nz8 extends ky0 {
    public long h1;

    public nz8(Context context, long j, TL_stars.SavedStarGift savedStarGift, stb stbVar, iic iicVar) {
        super(1, stbVar, context, false);
        this.h1 = 0L;
        F();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = u6f.b(context, 20.0f, xtb.G6, true, stbVar);
        b.setText(pf6.M0(2131749819, null));
        linearLayout.addView(b, tye.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = u6f.b(context, 14.0f, xtb.y6, false, stbVar);
        b2.setText(pf6.M0(2131749820, null));
        linearLayout.addView(b2, tye.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        a61 a61Var = new a61(stbVar, context, true);
        t2b D = c3b.v(this.a, false).D(j, true);
        qfc qfcVar = new qfc(context, this.a, 0, false, new me7(this, D, (byte) 9), new md8(this, a61Var, (byte) 16), null, stbVar);
        qfcVar.setSpanCount(3);
        qfcVar.setOverScrollMode(2);
        qfcVar.setScrollEnabled(false);
        linearLayout.addView(qfcVar, tye.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        a61Var.i(pf6.M0(2131749821, null), false, true);
        linearLayout.addView(a61Var, tye.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        a61Var.setEnabled(false);
        a61Var.setOnClickListener(new jg(this, D, savedStarGift, iicVar, (byte) 15));
        this.N = linearLayout;
    }
}
