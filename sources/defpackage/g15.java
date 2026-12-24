package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class g15 extends FrameLayout {
    public final a15 a;
    public final c15 b;
    public final i15 c;

    public g15(i15 i15Var, Context context) {
        super(context);
        int i = i15Var.y1;
        this.c = i15Var;
        Object obj = i15.N1;
        a15 a15Var = new a15(context, i15Var.H0);
        this.a = a15Var;
        addView(a15Var, n6f.d(18, 18.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(i15Var.x1);
        textView.setText(wi6.M0(2131745254, null));
        addView(textView, n6f.d(-2, -2.0f, 19, 54.0f, 0.0f, 0.0f, 0.0f));
        if (i15Var.n1 != Integer.MAX_VALUE) {
            a15Var.setVisibility(8);
            textView.setVisibility(8);
        }
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(i);
        textView2.setGravity(16);
        textView2.setPadding(bm.M(8.0f), 0, bm.M(14.0f), 0);
        textView2.setText(wi6.M0(2131745727, null));
        textView2.setOnClickListener(new th3(this, (byte) 26));
        addView(textView2, n6f.d(-2, -1.0f, 5, 0.0f, 0.0f, 6.0f, 0.0f));
        textView2.setVisibility(i15Var.C0() ? 0 : 8);
        c15 c15Var = this.b;
        if (c15Var == null) {
            c15 c15Var2 = new c15(i);
            this.b = c15Var2;
            c15Var2.b(i15Var.w1, false);
            this.b.setBounds(0, 0, bm.M(18.0f), bm.M(18.0f));
            textView2.setCompoundDrawables(null, null, this.b, null);
            textView2.setCompoundDrawablePadding(bm.M(2.0f));
            return;
        }
        c15Var.b(i15Var.w1, false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }
}
