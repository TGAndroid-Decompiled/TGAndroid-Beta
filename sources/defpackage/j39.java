package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class j39 extends vy0 {
    public long h1;

    public j39(Context context, long j, TL_stars.SavedStarGift savedStarGift, ayb aybVar, rmc rmcVar) {
        super(1, aybVar, context, false);
        this.h1 = 0L;
        G();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = mbf.b(context, 20.0f, eyb.A6, true, aybVar);
        b.setText(ii6.M0(2131749818, null));
        linearLayout.addView(b, j3f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = mbf.b(context, 14.0f, eyb.s6, false, aybVar);
        b2.setText(ii6.M0(2131749819, null));
        linearLayout.addView(b2, j3f.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        o61 o61Var = new o61(aybVar, context, true);
        v6b D = e7b.v(this.a, false).D(j, true);
        yjc yjcVar = new yjc(context, this.a, 0, false, new ch7(this, D, (byte) 9), new qe8(this, o61Var, (byte) 17), null, aybVar);
        yjcVar.setSpanCount(3);
        yjcVar.setOverScrollMode(2);
        yjcVar.setScrollEnabled(false);
        linearLayout.addView(yjcVar, j3f.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        o61Var.i(ii6.M0(2131749820, null), false, true);
        linearLayout.addView(o61Var, j3f.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        o61Var.setEnabled(false);
        o61Var.setOnClickListener(new wg(this, D, savedStarGift, rmcVar, (byte) 16));
        this.N = linearLayout;
    }
}
