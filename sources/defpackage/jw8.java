package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class jw8 extends nx0 {
    public long l1;

    public jw8(Context context, long j, TL_stars.SavedStarGift savedStarGift, kqb kqbVar, yec yecVar) {
        super(1, kqbVar, context, false);
        this.l1 = 0L;
        J();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = y2f.b(context, 20.0f, pqb.G6, true, kqbVar);
        b.setText(sc6.M0(2131749819, null));
        linearLayout.addView(b, que.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = y2f.b(context, 14.0f, pqb.y6, false, kqbVar);
        b2.setText(sc6.M0(2131749820, null));
        linearLayout.addView(b2, que.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        d51 d51Var = new d51(kqbVar, context, true);
        nza D = wza.v(this.a, false).D(j, true);
        hcc hccVar = new hcc(context, this.a, 0, false, new qb7(this, D, (byte) 8), new ka8(this, d51Var, (byte) 16), null, kqbVar);
        hccVar.setSpanCount(3);
        hccVar.setOverScrollMode(2);
        hccVar.setScrollEnabled(false);
        linearLayout.addView(hccVar, que.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        d51Var.i(sc6.M0(2131749821, null), false, true);
        linearLayout.addView(d51Var, que.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        d51Var.setEnabled(false);
        d51Var.setOnClickListener(new bg(this, D, savedStarGift, yecVar, (byte) 15));
        this.O = linearLayout;
    }
}
