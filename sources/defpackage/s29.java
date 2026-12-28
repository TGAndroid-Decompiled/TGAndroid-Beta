package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class s29 extends dz0 {
    public long k1;

    public s29(Context context, long j, dmc dmcVar, wie wieVar, v7f v7fVar) {
        super(1, wieVar, context, false);
        this.k1 = 0L;
        D();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = c0i.b(context, 20.0f, aje.A6, true, wieVar);
        b.setText(ki6.M0(2131749747, null));
        linearLayout.addView(b, nqh.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = c0i.b(context, 14.0f, aje.s6, false, wieVar);
        b2.setText(ki6.M0(2131749748, null));
        linearLayout.addView(b2, nqh.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        v61 v61Var = new v61(wieVar, context, true);
        f5b D = o5b.v(this.a, false).D(j, true);
        i64 i64Var = new i64(context, this.a, 0, false, new yf7(this, D, (byte) 11), new ed8(this, v61Var, (byte) 20), null, wieVar, (byte) 1);
        i64Var.setSpanCount(3);
        i64Var.setOverScrollMode(2);
        i64Var.setScrollEnabled(false);
        linearLayout.addView(i64Var, nqh.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        v61Var.i(ki6.M0(2131749749, null), false, true);
        linearLayout.addView(v61Var, nqh.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        v61Var.setEnabled(false);
        v61Var.setOnClickListener(new th(this, D, dmcVar, v7fVar, (byte) 16));
        this.Q = linearLayout;
    }
}
