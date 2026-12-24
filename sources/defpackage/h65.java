package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class h65 extends FrameLayout {
    public final b65 a;
    public final d65 b;
    public final j65 c;

    public h65(j65 j65Var, Context context) {
        super(context);
        int i = j65Var.B1;
        this.c = j65Var;
        Object obj = j65.Q1;
        b65 b65Var = new b65(context, j65Var.K0);
        this.a = b65Var;
        addView(b65Var, mgf.d(18, 18.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(j65Var.A1);
        textView.setText(xo6.M0(2131745223, null));
        addView(textView, mgf.d(-2, -2.0f, 19, 54.0f, 0.0f, 0.0f, 0.0f));
        if (j65Var.q1 != Integer.MAX_VALUE) {
            b65Var.setVisibility(8);
            textView.setVisibility(8);
        }
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(i);
        textView2.setGravity(16);
        textView2.setPadding(cn.M(8.0f), 0, cn.M(14.0f), 0);
        textView2.setText(xo6.M0(2131745696, null));
        textView2.setOnClickListener(new xk3(this, (byte) 27));
        addView(textView2, mgf.d(-2, -1.0f, 5, 0.0f, 0.0f, 6.0f, 0.0f));
        textView2.setVisibility(j65Var.C0() ? 0 : 8);
        d65 d65Var = this.b;
        if (d65Var == null) {
            d65 d65Var2 = new d65(i);
            this.b = d65Var2;
            d65Var2.b(j65Var.z1, false);
            this.b.setBounds(0, 0, cn.M(18.0f), cn.M(18.0f));
            textView2.setCompoundDrawables(null, null, this.b, null);
            textView2.setCompoundDrawablePadding(cn.M(2.0f));
            return;
        }
        d65Var.b(j65Var.z1, false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }
}
