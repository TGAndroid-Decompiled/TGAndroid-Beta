package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class tw8 extends my0 {
    public long l1;

    public tw8(Context context, long j, TL_stars.SavedStarGift savedStarGift, wqb wqbVar, jfc jfcVar) {
        super(1, wqbVar, context, false);
        this.l1 = 0L;
        J();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = k3f.b(context, 20.0f, brb.G6, true, wqbVar);
        b.setText(nd6.M0(2131749795, null));
        linearLayout.addView(b, dve.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = k3f.b(context, 14.0f, brb.y6, false, wqbVar);
        b2.setText(nd6.M0(2131749796, null));
        linearLayout.addView(b2, dve.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        c61 c61Var = new c61(wqbVar, context, true);
        vza D = e0b.v(this.a, false).D(j, true);
        scc sccVar = new scc(context, this.a, 0, false, new yb7(this, D, (byte) 10), new va8(this, c61Var, (byte) 16), null, wqbVar);
        sccVar.setSpanCount(3);
        sccVar.setOverScrollMode(2);
        sccVar.setScrollEnabled(false);
        linearLayout.addView(sccVar, dve.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        c61Var.i(nd6.M0(2131749797, null), false, true);
        linearLayout.addView(c61Var, dve.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        c61Var.setEnabled(false);
        c61Var.setOnClickListener(new ch(this, D, savedStarGift, jfcVar, (byte) 15));
        this.O = linearLayout;
    }
}
