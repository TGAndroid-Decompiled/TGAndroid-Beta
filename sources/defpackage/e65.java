package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class e65 extends FrameLayout {
    public final y55 a;
    public final a65 b;
    public final g65 c;

    public e65(g65 g65Var, Context context) {
        super(context);
        int i = g65Var.A1;
        this.c = g65Var;
        Object obj = g65.W1;
        y55 y55Var = new y55(context, g65Var.K0);
        this.a = y55Var;
        addView(y55Var, eff.d(18, 18.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(g65Var.z1);
        textView.setText(uo6.M0(2131745226, null));
        addView(textView, eff.d(-2, -2.0f, 19, 54.0f, 0.0f, 0.0f, 0.0f));
        if (g65Var.k1 != 0 && g65Var.p1 != Integer.MAX_VALUE) {
            y55Var.setVisibility(8);
            textView.setVisibility(8);
        }
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(i);
        textView2.setGravity(16);
        textView2.setPadding(cn.M(8.0f), 0, cn.M(14.0f), 0);
        textView2.setText(uo6.M0(2131745699, null));
        textView2.setOnClickListener(new vk3(this, (byte) 28));
        addView(textView2, eff.d(-2, -1.0f, 5, 0.0f, 0.0f, 6.0f, 0.0f));
        textView2.setVisibility(g65Var.C0() ? 0 : 8);
        a65 a65Var = this.b;
        if (a65Var == null) {
            a65 a65Var2 = new a65(i);
            this.b = a65Var2;
            a65Var2.b(g65Var.y1, false);
            this.b.setBounds(0, 0, cn.M(18.0f), cn.M(18.0f));
            textView2.setCompoundDrawables(null, null, this.b, null);
            textView2.setCompoundDrawablePadding(cn.M(2.0f));
            return;
        }
        a65Var.b(g65Var.y1, false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }
}
