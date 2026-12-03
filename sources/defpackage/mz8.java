package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class mz8 extends ky0 {
    public long h1;

    public mz8(Context context, long j, TL_stars.SavedStarGift savedStarGift, rtb rtbVar, hic hicVar) {
        super(1, rtbVar, context, false);
        this.h1 = 0L;
        F();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = t6f.b(context, 20.0f, wtb.G6, true, rtbVar);
        b.setText(of6.M0(2131749819, null));
        linearLayout.addView(b, sye.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = t6f.b(context, 14.0f, wtb.y6, false, rtbVar);
        b2.setText(of6.M0(2131749820, null));
        linearLayout.addView(b2, sye.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        a61 a61Var = new a61(rtbVar, context, true);
        s2b D = b3b.v(this.a, false).D(j, true);
        pfc pfcVar = new pfc(context, this.a, 0, false, new le7(this, D, (byte) 9), new ld8(this, a61Var, (byte) 16), null, rtbVar);
        pfcVar.setSpanCount(3);
        pfcVar.setOverScrollMode(2);
        pfcVar.setScrollEnabled(false);
        linearLayout.addView(pfcVar, sye.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        a61Var.i(of6.M0(2131749821, null), false, true);
        linearLayout.addView(a61Var, sye.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        a61Var.setEnabled(false);
        a61Var.setOnClickListener(new jg(this, D, savedStarGift, hicVar, (byte) 15));
        this.N = linearLayout;
    }
}
