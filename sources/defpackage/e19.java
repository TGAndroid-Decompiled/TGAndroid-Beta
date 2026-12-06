package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class e19 extends qy0 {
    public long h1;

    public e19(Context context, long j, TL_stars.SavedStarGift savedStarGift, nvb nvbVar, ekc ekcVar) {
        super(1, nvbVar, context, false);
        this.h1 = 0L;
        F();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = s8f.b(context, 20.0f, svb.G6, true, nvbVar);
        b.setText(fg6.M0(2131749820, null));
        linearLayout.addView(b, n0f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = s8f.b(context, 14.0f, svb.y6, false, nvbVar);
        b2.setText(fg6.M0(2131749821, null));
        linearLayout.addView(b2, n0f.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        g61 g61Var = new g61(nvbVar, context, true);
        o4b D = x4b.v(this.a, false).D(j, true);
        mhc mhcVar = new mhc(context, this.a, 0, false, new ff7(this, D, (byte) 9), new bf8(this, g61Var, (byte) 15), null, nvbVar);
        mhcVar.setSpanCount(3);
        mhcVar.setOverScrollMode(2);
        mhcVar.setScrollEnabled(false);
        linearLayout.addView(mhcVar, n0f.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        g61Var.i(fg6.M0(2131749822, null), false, true);
        linearLayout.addView(g61Var, n0f.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        g61Var.setEnabled(false);
        g61Var.setOnClickListener(new qg(this, D, savedStarGift, ekcVar, (byte) 16));
        this.N = linearLayout;
    }
}
