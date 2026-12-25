package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class sa9 extends h01 {
    public long k1;

    public sa9(Context context, long j, TL_stars.SavedStarGift savedStarGift, z6c z6cVar, uwc uwcVar) {
        super(1, z6cVar, context, false);
        this.k1 = 0L;
        E();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = eof.b(context, 20.0f, d7c.A6, true, z6cVar);
        b.setText(uo6.M0(2131749747, null));
        linearLayout.addView(b, eff.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = eof.b(context, 14.0f, d7c.s6, false, z6cVar);
        b2.setText(uo6.M0(2131749748, null));
        linearLayout.addView(b2, eff.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        d81 d81Var = new d81(z6cVar, context, true);
        qfb D = zfb.v(this.a, false).D(j, true);
        ptc ptcVar = new ptc(context, this.a, 0, false, new ym7(this, D, (byte) 11), new nk8(this, d81Var, (byte) 19), null, z6cVar);
        ptcVar.setSpanCount(3);
        ptcVar.setOverScrollMode(2);
        ptcVar.setScrollEnabled(false);
        linearLayout.addView(ptcVar, eff.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        d81Var.i(uo6.M0(2131749749, null), false, true);
        linearLayout.addView(d81Var, eff.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        d81Var.setEnabled(false);
        d81Var.setOnClickListener(new xh(this, D, savedStarGift, uwcVar, (byte) 16));
        this.Q = linearLayout;
    }
}
