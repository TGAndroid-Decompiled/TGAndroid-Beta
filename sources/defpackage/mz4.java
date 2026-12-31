package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class mz4 extends FrameLayout {
    public final gz4 a;
    public final iz4 b;
    public final nz4 c;

    public mz4(nz4 nz4Var, Context context) {
        super(context);
        int i = nz4Var.y1;
        this.c = nz4Var;
        int i2 = nz4.U1;
        gz4 gz4Var = new gz4(context, nz4Var.K0);
        this.a = gz4Var;
        addView(gz4Var, g2i.d(18, 18.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(nz4Var.x1);
        textView.setText(rf6.M0(2131745193, null));
        addView(textView, g2i.d(-2, -2.0f, 19, 54.0f, 0.0f, 0.0f, 0.0f));
        byte b = nz4Var.k1;
        if (b != 0 && nz4Var.o1 != Integer.MAX_VALUE) {
            gz4Var.setVisibility(8);
            textView.setVisibility(8);
        }
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(i);
        textView2.setGravity(16);
        textView2.setPadding(pm.M(8.0f), 0, pm.M(14.0f), 0);
        textView2.setText(rf6.M0(2131745666, null));
        textView2.setOnClickListener(new dg3(this, (byte) 28));
        addView(textView2, g2i.d(-2, -1.0f, 5, 0.0f, 0.0f, 6.0f, 0.0f));
        textView2.setVisibility(b == 0 ? 0 : 8);
        iz4 iz4Var = this.b;
        if (iz4Var == null) {
            iz4 iz4Var2 = new iz4(i);
            this.b = iz4Var2;
            iz4Var2.b(nz4Var.w1, false);
            this.b.setBounds(0, 0, pm.M(18.0f), pm.M(18.0f));
            textView2.setCompoundDrawables(null, null, this.b, null);
            textView2.setCompoundDrawablePadding(pm.M(2.0f));
            return;
        }
        iz4Var.b(nz4Var.w1, false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }
}
