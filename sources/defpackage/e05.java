package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class e05 extends FrameLayout {
    public final yz4 a;
    public final a05 b;
    public final g05 c;

    public e05(g05 g05Var, Context context) {
        super(context);
        int i = g05Var.y1;
        this.c = g05Var;
        Object obj = g05.N1;
        yz4 yz4Var = new yz4(context, g05Var.H0);
        this.a = yz4Var;
        addView(yz4Var, b1f.d(18, 18.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(g05Var.x1);
        textView.setText(jh6.M0(2131745320, null));
        addView(textView, b1f.d(-2, -2.0f, 19, 54.0f, 0.0f, 0.0f, 0.0f));
        if (g05Var.n1 != Integer.MAX_VALUE) {
            yz4Var.setVisibility(8);
            textView.setVisibility(8);
        }
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(i);
        textView2.setGravity(16);
        textView2.setPadding(am.M(8.0f), 0, am.M(14.0f), 0);
        textView2.setText(jh6.M0(2131745793, null));
        textView2.setOnClickListener(new jh3(this, (byte) 25));
        addView(textView2, b1f.d(-2, -1.0f, 5, 0.0f, 0.0f, 6.0f, 0.0f));
        textView2.setVisibility(g05Var.B0() ? 0 : 8);
        a05 a05Var = this.b;
        if (a05Var == null) {
            a05 a05Var2 = new a05(i);
            this.b = a05Var2;
            a05Var2.b(g05Var.w1, false);
            this.b.setBounds(0, 0, am.M(18.0f), am.M(18.0f));
            textView2.setCompoundDrawables(null, null, this.b, null);
            textView2.setCompoundDrawablePadding(am.M(2.0f));
            return;
        }
        a05Var.b(g05Var.w1, false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }
}
