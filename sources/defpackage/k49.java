package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class k49 extends dz0 {
    public long k1;

    public k49(Context context, long j, voc vocVar, ule uleVar, mbf mbfVar) {
        super(1, uleVar, context, false);
        this.k1 = 0L;
        D();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = s3i.b(context, 20.0f, yle.A6, true, uleVar);
        b.setText(fj6.M0(2131749747, null));
        linearLayout.addView(b, euh.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = s3i.b(context, 14.0f, yle.s6, false, uleVar);
        b2.setText(fj6.M0(2131749748, null));
        linearLayout.addView(b2, euh.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        w61 w61Var = new w61(uleVar, context, true);
        y6b D = h7b.v(this.a, false).D(j, true);
        j64 j64Var = new j64(context, this.a, 0, false, new fh7(this, D, (byte) 11), new ve8(this, w61Var, (byte) 21), null, uleVar, (byte) 1);
        j64Var.setSpanCount(3);
        j64Var.setOverScrollMode(2);
        j64Var.setScrollEnabled(false);
        linearLayout.addView(j64Var, euh.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        w61Var.i(fj6.M0(2131749749, null), false, true);
        linearLayout.addView(w61Var, euh.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        w61Var.setEnabled(false);
        w61Var.setOnClickListener(new th(this, D, vocVar, mbfVar, (byte) 16));
        this.Q = linearLayout;
    }
}
