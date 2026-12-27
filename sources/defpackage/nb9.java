package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
public final class nb9 extends d01 {
    public long k1;

    public nb9(Context context, long j, TL_stars.SavedStarGift savedStarGift, krd krdVar, ihe iheVar) {
        super(1, krdVar, context, false);
        this.k1 = 0L;
        D();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = c9h.b(context, 20.0f, ord.A6, true, krdVar);
        b.setText(qo6.M0(2131749747, null));
        linearLayout.addView(b, tzg.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = c9h.b(context, 14.0f, ord.s6, false, krdVar);
        b2.setText(qo6.M0(2131749748, null));
        linearLayout.addView(b2, tzg.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        z71 z71Var = new z71(krdVar, context, true);
        jgb D = sgb.v(this.a, false).D(j, true);
        cee ceeVar = new cee(context, this.a, 0, false, new en7(this, D, (byte) 11), new il8(this, z71Var, (byte) 20), null, krdVar);
        ceeVar.setSpanCount(3);
        ceeVar.setOverScrollMode(2);
        ceeVar.setScrollEnabled(false);
        linearLayout.addView(ceeVar, tzg.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        z71Var.i(qo6.M0(2131749749, null), false, true);
        linearLayout.addView(z71Var, tzg.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        z71Var.setEnabled(false);
        z71Var.setOnClickListener(new wh(this, D, savedStarGift, iheVar, (byte) 16));
        this.Q = linearLayout;
    }
}
