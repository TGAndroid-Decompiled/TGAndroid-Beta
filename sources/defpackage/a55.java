package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class a55 extends FrameLayout {
    public final u45 a;
    public final w45 b;
    public final c55 c;

    public a55(c55 c55Var, Context context) {
        super(context);
        int i = c55Var.B1;
        this.c = c55Var;
        Object obj = c55.Q1;
        u45 u45Var = new u45(context, c55Var.K0);
        this.a = u45Var;
        addView(u45Var, zdf.d(18, 18.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(c55Var.A1);
        textView.setText(on6.M0(2131745268, null));
        addView(textView, zdf.d(-2, -2.0f, 19, 54.0f, 0.0f, 0.0f, 0.0f));
        if (c55Var.q1 != Integer.MAX_VALUE) {
            u45Var.setVisibility(8);
            textView.setVisibility(8);
        }
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(i);
        textView2.setGravity(16);
        textView2.setPadding(cm.M(8.0f), 0, cm.M(14.0f), 0);
        textView2.setText(on6.M0(2131745741, null));
        textView2.setOnClickListener(new kk3(this, (byte) 26));
        addView(textView2, zdf.d(-2, -1.0f, 5, 0.0f, 0.0f, 6.0f, 0.0f));
        textView2.setVisibility(c55Var.B0() ? 0 : 8);
        w45 w45Var = this.b;
        if (w45Var == null) {
            w45 w45Var2 = new w45(i);
            this.b = w45Var2;
            w45Var2.b(c55Var.z1, false);
            this.b.setBounds(0, 0, cm.M(18.0f), cm.M(18.0f));
            textView2.setCompoundDrawables(null, null, this.b, null);
            textView2.setCompoundDrawablePadding(cm.M(2.0f));
            return;
        }
        w45Var.b(c55Var.z1, false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }
}
