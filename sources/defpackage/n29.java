package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class n29 extends vy0 {
    public long h1;

    public n29(Context context, long j, TL_stars.SavedStarGift savedStarGift, iwb iwbVar, ykc ykcVar) {
        super(1, iwbVar, context, false);
        this.h1 = 0L;
        G();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = n9f.b(context, 20.0f, nwb.G6, true, iwbVar);
        b.setText(kh6.M0(2131749821, null));
        linearLayout.addView(b, k1f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = n9f.b(context, 14.0f, nwb.y6, false, iwbVar);
        b2.setText(kh6.M0(2131749822, null));
        linearLayout.addView(b2, k1f.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        l61 l61Var = new l61(iwbVar, context, true);
        j5b D = s5b.v(this.a, false).D(j, true);
        gic gicVar = new gic(context, this.a, 0, false, new lg7(this, D, (byte) 9), new gg8(this, l61Var, (byte) 15), null, iwbVar);
        gicVar.setSpanCount(3);
        gicVar.setOverScrollMode(2);
        gicVar.setScrollEnabled(false);
        linearLayout.addView(gicVar, k1f.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        l61Var.i(kh6.M0(2131749823, null), false, true);
        linearLayout.addView(l61Var, k1f.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        l61Var.setEnabled(false);
        l61Var.setOnClickListener(new wg(this, D, savedStarGift, ykcVar, (byte) 16));
        this.N = linearLayout;
    }
}
