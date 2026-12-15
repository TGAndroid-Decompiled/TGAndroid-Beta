package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class u05 extends FrameLayout {
    public final o05 a;
    public final q05 b;
    public final w05 c;

    public u05(w05 w05Var, Context context) {
        super(context);
        int i = w05Var.y1;
        this.c = w05Var;
        Object obj = w05.N1;
        o05 o05Var = new o05(context, w05Var.H0);
        this.a = o05Var;
        addView(o05Var, x2f.d(18, 18.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(w05Var.x1);
        textView.setText(fi6.M0(2131745304, null));
        addView(textView, x2f.d(-2, -2.0f, 19, 54.0f, 0.0f, 0.0f, 0.0f));
        if (w05Var.n1 != Integer.MAX_VALUE) {
            o05Var.setVisibility(8);
            textView.setVisibility(8);
        }
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(i);
        textView2.setGravity(16);
        textView2.setPadding(bm.M(8.0f), 0, bm.M(14.0f), 0);
        textView2.setText(fi6.M0(2131745777, null));
        textView2.setOnClickListener(new vh3(this, (byte) 25));
        addView(textView2, x2f.d(-2, -1.0f, 5, 0.0f, 0.0f, 6.0f, 0.0f));
        textView2.setVisibility(w05Var.B0() ? 0 : 8);
        q05 q05Var = this.b;
        if (q05Var == null) {
            q05 q05Var2 = new q05(i);
            this.b = q05Var2;
            q05Var2.b(w05Var.w1, false);
            this.b.setBounds(0, 0, bm.M(18.0f), bm.M(18.0f));
            textView2.setCompoundDrawables(null, null, this.b, null);
            textView2.setCompoundDrawablePadding(bm.M(2.0f));
            return;
        }
        q05Var.b(w05Var.w1, false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }
}
