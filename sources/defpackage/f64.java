package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class f64 extends LinearLayout {
    public final fw3 a;
    public final TextView b;
    public e64 c;

    public f64(Context context, nvb nvbVar) {
        super(context);
        setOrientation(0);
        fw3 fw3Var = new fw3(context, nvbVar);
        this.a = fw3Var;
        fw3Var.setLines(1);
        fw3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new d64(this)};
        fw3Var.setInputType(16384);
        fw3Var.setFilters(inputFilterArr);
        fw3Var.setTextSize(1, 16.0f);
        qwb.X(fw3Var, svb.Le, nvbVar);
        qwb.G(fw3Var, svb.Yc, nvbVar);
        qwb.C(fw3Var, svb.lg, nvbVar);
        int i = svb.Me;
        qwb.l(fw3Var, 34, i, nvbVar);
        qwb.D(fw3Var, i, nvbVar);
        qwb.l(fw3Var, 30, svb.Ne, nvbVar);
        qwb.l(fw3Var, 36, svb.mg, nvbVar);
        fw3Var.setBackground(null);
        fw3Var.setHint(fg6.M0(2131753463, null));
        fw3Var.addTextChangedListener(new d7(this, (byte) 22));
        fw3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        qwb.X(textView, svb.j5, nvbVar);
        if (fg6.a0) {
            LinearLayout.LayoutParams t = n0f.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(fw3Var, t);
            addView(textView, n0f.t(-2, -2, 16, 0, 0, 20, 0));
            return;
        }
        addView(textView, n0f.t(-2, -2, 16, 20, 0, 0, 0));
        addView(fw3Var, n0f.t(-1, -2, 16, 36, 0, 20, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), 1073741824));
    }

    public void setAfterTextChangedListener(e64 e64Var) {
        this.c = e64Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
