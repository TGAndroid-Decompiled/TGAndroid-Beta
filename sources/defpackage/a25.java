package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class a25 extends FrameLayout {
    public final u15 a;
    public final w15 b;
    public final b25 c;

    public a25(b25 b25Var, Context context) {
        super(context);
        int i = b25Var.y1;
        this.c = b25Var;
        int i2 = b25.U1;
        u15 u15Var = new u15(context, b25Var.K0);
        this.a = u15Var;
        addView(u15Var, nqh.d(18, 18.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(b25Var.x1);
        textView.setText(ki6.M0(2131745226, null));
        addView(textView, nqh.d(-2, -2.0f, 19, 54.0f, 0.0f, 0.0f, 0.0f));
        byte b = b25Var.k1;
        if (b != 0 && b25Var.o1 != Integer.MAX_VALUE) {
            u15Var.setVisibility(8);
            textView.setVisibility(8);
        }
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(i);
        textView2.setGravity(16);
        textView2.setPadding(nm.M(8.0f), 0, nm.M(14.0f), 0);
        textView2.setText(ki6.M0(2131745699, null));
        textView2.setOnClickListener(new th3(this, (byte) 28));
        addView(textView2, nqh.d(-2, -1.0f, 5, 0.0f, 0.0f, 6.0f, 0.0f));
        textView2.setVisibility(b == 0 ? 0 : 8);
        w15 w15Var = this.b;
        if (w15Var == null) {
            w15 w15Var2 = new w15(i);
            this.b = w15Var2;
            w15Var2.b(b25Var.w1, false);
            this.b.setBounds(0, 0, nm.M(18.0f), nm.M(18.0f));
            textView2.setCompoundDrawables(null, null, this.b, null);
            textView2.setCompoundDrawablePadding(nm.M(2.0f));
            return;
        }
        w15Var.b(b25Var.w1, false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }
}
