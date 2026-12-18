package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class da9 extends jz0 {
    public long k1;

    public da9(Context context, long j, TL_stars.SavedStarGift savedStarGift, f6c f6cVar, qvc qvcVar) {
        super(1, f6cVar, context, false);
        this.k1 = 0L;
        D();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = ymf.b(context, 20.0f, j6c.A6, true, f6cVar);
        b.setText(on6.M0(2131749794, null));
        linearLayout.addView(b, zdf.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = ymf.b(context, 14.0f, j6c.s6, false, f6cVar);
        b2.setText(on6.M0(2131749795, null));
        linearLayout.addView(b2, zdf.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        f71 f71Var = new f71(f6cVar, context, true);
        reb D = afb.v(this.a, false).D(j, true);
        qsc qscVar = new qsc(context, this.a, 0, false, new tm7(this, D, (byte) 9), new kk8(this, f71Var, (byte) 18), null, f6cVar);
        qscVar.setSpanCount(3);
        qscVar.setOverScrollMode(2);
        qscVar.setScrollEnabled(false);
        linearLayout.addView(qscVar, zdf.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        f71Var.i(on6.M0(2131749796, null), false, true);
        linearLayout.addView(f71Var, zdf.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        f71Var.setEnabled(false);
        f71Var.setOnClickListener(new xg(this, D, savedStarGift, qvcVar, (byte) 16));
        this.Q = linearLayout;
    }
}
