package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ez8 extends sy0 {
    public long k1;

    public ez8(Context context, long j, etc etcVar, wue wueVar, qjf qjfVar) {
        super(1, wueVar, context, false);
        this.k1 = 0L;
        D();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = nci.b(context, 20.0f, ave.A6, true, wueVar);
        b.setText(rf6.M0(2131749747, null));
        linearLayout.addView(b, g2i.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = nci.b(context, 14.0f, ave.s6, false, wueVar);
        b2.setText(rf6.M0(2131749748, null));
        linearLayout.addView(b2, g2i.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        k61 k61Var = new k61(wueVar, context, true);
        c0b D = l0b.v(this.a, false).D(j, true);
        l44 l44Var = new l44(context, this.a, 0, false, new cd7(this, D, (byte) 11), new ga8(this, k61Var, (byte) 20), null, wueVar, (byte) 1);
        l44Var.setSpanCount(3);
        l44Var.setOverScrollMode(2);
        l44Var.setScrollEnabled(false);
        linearLayout.addView(l44Var, g2i.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        k61Var.i(rf6.M0(2131749749, null), false, true);
        linearLayout.addView(k61Var, g2i.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        k61Var.setEnabled(false);
        k61Var.setOnClickListener(new vh(this, D, etcVar, qjfVar, (byte) 16));
        this.Q = linearLayout;
    }
}
