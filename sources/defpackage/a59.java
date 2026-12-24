package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class a59 extends ry0 {
    public long h1;

    public a59(Context context, long j, TL_stars.SavedStarGift savedStarGift, k0c k0cVar, upc upcVar) {
        super(1, k0cVar, context, false);
        this.h1 = 0L;
        F();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = sef.b(context, 20.0f, p0c.A6, true, k0cVar);
        b.setText(wi6.M0(2131749781, null));
        linearLayout.addView(b, n6f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = sef.b(context, 14.0f, p0c.s6, false, k0cVar);
        b2.setText(wi6.M0(2131749782, null));
        linearLayout.addView(b2, n6f.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        l61 l61Var = new l61(k0cVar, context, true);
        r8b D = a9b.v(this.a, false).D(j, true);
        pmc pmcVar = new pmc(context, this.a, 0, false, new ji7(this, D, (byte) 9), new if8(this, l61Var, (byte) 18), null, k0cVar);
        pmcVar.setSpanCount(3);
        pmcVar.setOverScrollMode(2);
        pmcVar.setScrollEnabled(false);
        linearLayout.addView(pmcVar, n6f.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        l61Var.i(wi6.M0(2131749783, null), false, true);
        linearLayout.addView(l61Var, n6f.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        l61Var.setEnabled(false);
        l61Var.setOnClickListener(new wg(this, D, savedStarGift, upcVar, (byte) 16));
        this.N = linearLayout;
    }
}
