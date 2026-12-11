package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class c29 extends vy0 {
    public long h1;

    public c29(Context context, long j, TL_stars.SavedStarGift savedStarGift, ewb ewbVar, pkc pkcVar) {
        super(1, ewbVar, context, false);
        this.h1 = 0L;
        F();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = e9f.b(context, 20.0f, jwb.G6, true, ewbVar);
        b.setText(jh6.M0(2131749822, null));
        linearLayout.addView(b, b1f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = e9f.b(context, 14.0f, jwb.y6, false, ewbVar);
        b2.setText(jh6.M0(2131749823, null));
        linearLayout.addView(b2, b1f.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        l61 l61Var = new l61(ewbVar, context, true);
        f5b D = o5b.v(this.a, false).D(j, true);
        whc whcVar = new whc(context, this.a, 0, false, new yf7(this, D, (byte) 9), new ld8(this, l61Var, (byte) 16), null, ewbVar);
        whcVar.setSpanCount(3);
        whcVar.setOverScrollMode(2);
        whcVar.setScrollEnabled(false);
        linearLayout.addView(whcVar, b1f.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        l61Var.i(jh6.M0(2131749824, null), false, true);
        linearLayout.addView(l61Var, b1f.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        l61Var.setEnabled(false);
        l61Var.setOnClickListener(new vg(this, D, savedStarGift, pkcVar, (byte) 16));
        this.N = linearLayout;
    }
}
