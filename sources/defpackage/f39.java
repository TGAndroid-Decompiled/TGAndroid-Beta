package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class f39 extends vy0 {
    public long h1;

    public f39(Context context, long j, TL_stars.SavedStarGift savedStarGift, rxb rxbVar, imc imcVar) {
        super(1, rxbVar, context, false);
        this.h1 = 0L;
        G();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = abf.b(context, 20.0f, vxb.A6, true, rxbVar);
        b.setText(fi6.M0(2131749818, null));
        linearLayout.addView(b, x2f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = abf.b(context, 14.0f, vxb.s6, false, rxbVar);
        b2.setText(fi6.M0(2131749819, null));
        linearLayout.addView(b2, x2f.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        o61 o61Var = new o61(rxbVar, context, true);
        r6b D = a7b.v(this.a, false).D(j, true);
        pjc pjcVar = new pjc(context, this.a, 0, false, new yg7(this, D, (byte) 9), new me8(this, o61Var, (byte) 17), null, rxbVar);
        pjcVar.setSpanCount(3);
        pjcVar.setOverScrollMode(2);
        pjcVar.setScrollEnabled(false);
        linearLayout.addView(pjcVar, x2f.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        o61Var.i(fi6.M0(2131749820, null), false, true);
        linearLayout.addView(o61Var, x2f.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        o61Var.setEnabled(false);
        o61Var.setOnClickListener(new wg(this, D, savedStarGift, imcVar, (byte) 16));
        this.N = linearLayout;
    }
}
