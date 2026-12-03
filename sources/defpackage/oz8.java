package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class oz8 extends ly0 {
    public long h1;

    public oz8(Context context, long j, TL_stars.SavedStarGift savedStarGift, stb stbVar, iic iicVar) {
        super(1, stbVar, context, false);
        this.h1 = 0L;
        F();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = t6f.b(context, 20.0f, wtb.G6, true, stbVar);
        b.setText(qf6.M0(2131749819, null));
        linearLayout.addView(b, sye.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = t6f.b(context, 14.0f, wtb.y6, false, stbVar);
        b2.setText(qf6.M0(2131749820, null));
        linearLayout.addView(b2, sye.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        b61 b61Var = new b61(stbVar, context, true);
        t2b D = c3b.v(this.a, false).D(j, true);
        qfc qfcVar = new qfc(context, this.a, 0, false, new ne7(this, D, (byte) 9), new md8(this, b61Var, (byte) 16), null, stbVar);
        qfcVar.setSpanCount(3);
        qfcVar.setOverScrollMode(2);
        qfcVar.setScrollEnabled(false);
        linearLayout.addView(qfcVar, sye.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        b61Var.i(qf6.M0(2131749821, null), false, true);
        linearLayout.addView(b61Var, sye.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        b61Var.setEnabled(false);
        b61Var.setOnClickListener(new kg(this, D, savedStarGift, iicVar, (byte) 15));
        this.N = linearLayout;
    }
}
