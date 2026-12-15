package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class l39 extends vy0 {
    public long h1;

    public l39(Context context, long j, TL_stars.SavedStarGift savedStarGift, cyb cybVar, umc umcVar) {
        super(1, cybVar, context, false);
        this.h1 = 0L;
        G();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = obf.b(context, 20.0f, gyb.A6, true, cybVar);
        b.setText(ki6.M0(2131749818, null));
        linearLayout.addView(b, l3f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = obf.b(context, 14.0f, gyb.s6, false, cybVar);
        b2.setText(ki6.M0(2131749819, null));
        linearLayout.addView(b2, l3f.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        o61 o61Var = new o61(cybVar, context, true);
        x6b D = g7b.v(this.a, false).D(j, true);
        akc akcVar = new akc(context, this.a, 0, false, new eh7(this, D, (byte) 9), new se8(this, o61Var, (byte) 17), null, cybVar);
        akcVar.setSpanCount(3);
        akcVar.setOverScrollMode(2);
        akcVar.setScrollEnabled(false);
        linearLayout.addView(akcVar, l3f.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        o61Var.i(ki6.M0(2131749820, null), false, true);
        linearLayout.addView(o61Var, l3f.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        o61Var.setEnabled(false);
        o61Var.setOnClickListener(new wg(this, D, savedStarGift, umcVar, (byte) 16));
        this.N = linearLayout;
    }
}
