package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class sy8 extends yx0 {
    public long h1;

    public sy8(Context context, long j, TL_stars.SavedStarGift savedStarGift, vsb vsbVar, hhc hhcVar) {
        super(1, vsbVar, context, false);
        this.h1 = 0L;
        G();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = r5f.b(context, 20.0f, zsb.G6, true, vsbVar);
        b.setText(ue6.M0(2131749819, null));
        linearLayout.addView(b, rxe.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = r5f.b(context, 14.0f, zsb.y6, false, vsbVar);
        b2.setText(ue6.M0(2131749820, null));
        linearLayout.addView(b2, rxe.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        o51 o51Var = new o51(vsbVar, context, true);
        w1b D = f2b.v(this.a, false).D(j, true);
        qec qecVar = new qec(context, this.a, 0, false, new td7(this, D, (byte) 9), new sc8(this, o51Var, (byte) 16), null, vsbVar);
        qecVar.setSpanCount(3);
        qecVar.setOverScrollMode(2);
        qecVar.setScrollEnabled(false);
        linearLayout.addView(qecVar, rxe.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        o51Var.i(ue6.M0(2131749821, null), false, true);
        linearLayout.addView(o51Var, rxe.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        o51Var.setEnabled(false);
        o51Var.setOnClickListener(new bg(this, D, savedStarGift, hhcVar, (byte) 15));
        this.N = linearLayout;
    }
}
