package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class b25 extends FrameLayout {
    public final v15 a;
    public final x15 b;
    public final c25 c;

    public b25(c25 c25Var, Context context) {
        super(context);
        int i = c25Var.y1;
        this.c = c25Var;
        int i2 = c25.U1;
        v15 v15Var = new v15(context, c25Var.K0);
        this.a = v15Var;
        addView(v15Var, euh.d(18, 18.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(c25Var.x1);
        textView.setText(fj6.M0(2131745193, null));
        addView(textView, euh.d(-2, -2.0f, 19, 54.0f, 0.0f, 0.0f, 0.0f));
        byte b = c25Var.k1;
        if (b != 0 && c25Var.o1 != Integer.MAX_VALUE) {
            v15Var.setVisibility(8);
            textView.setVisibility(8);
        }
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(i);
        textView2.setGravity(16);
        textView2.setPadding(nm.M(8.0f), 0, nm.M(14.0f), 0);
        textView2.setText(fj6.M0(2131745666, null));
        textView2.setOnClickListener(new uh3(this, (byte) 28));
        addView(textView2, euh.d(-2, -1.0f, 5, 0.0f, 0.0f, 6.0f, 0.0f));
        textView2.setVisibility(b == 0 ? 0 : 8);
        x15 x15Var = this.b;
        if (x15Var == null) {
            x15 x15Var2 = new x15(i);
            this.b = x15Var2;
            x15Var2.b(c25Var.w1, false);
            this.b.setBounds(0, 0, nm.M(18.0f), nm.M(18.0f));
            textView2.setCompoundDrawables(null, null, this.b, null);
            textView2.setCompoundDrawablePadding(nm.M(2.0f));
            return;
        }
        x15Var.b(c25Var.w1, false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }
}
