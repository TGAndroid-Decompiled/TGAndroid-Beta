package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class h64 extends LinearLayout {
    public final hw3 a;
    public final TextView b;
    public g64 c;

    public h64(Context context, ewb ewbVar) {
        super(context);
        setOrientation(0);
        hw3 hw3Var = new hw3(context, ewbVar);
        this.a = hw3Var;
        hw3Var.setLines(1);
        hw3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new f64(this)};
        hw3Var.setInputType(16384);
        hw3Var.setFilters(inputFilterArr);
        hw3Var.setTextSize(1, 16.0f);
        hxb.X(hw3Var, jwb.Le, ewbVar);
        hxb.G(hw3Var, jwb.Yc, ewbVar);
        hxb.C(hw3Var, jwb.lg, ewbVar);
        int i = jwb.Me;
        hxb.l(hw3Var, 34, i, ewbVar);
        hxb.D(hw3Var, i, ewbVar);
        hxb.l(hw3Var, 30, jwb.Ne, ewbVar);
        hxb.l(hw3Var, 36, jwb.mg, ewbVar);
        hw3Var.setBackground(null);
        hw3Var.setHint(jh6.M0(2131753464, null));
        hw3Var.addTextChangedListener(new d7(this, (byte) 21));
        hw3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        hxb.X(textView, jwb.j5, ewbVar);
        if (jh6.a0) {
            LinearLayout.LayoutParams t = b1f.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(hw3Var, t);
            addView(textView, b1f.t(-2, -2, 16, 0, 0, 20, 0));
            return;
        }
        addView(textView, b1f.t(-2, -2, 16, 20, 0, 0, 0));
        addView(hw3Var, b1f.t(-1, -2, 16, 36, 0, 20, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(50.0f), 1073741824));
    }

    public void setAfterTextChangedListener(g64 g64Var) {
        this.c = g64Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
