package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class b64 extends LinearLayout {
    public final bw3 a;
    public final TextView b;
    public a64 c;

    public b64(Context context, hvb hvbVar) {
        super(context);
        setOrientation(0);
        bw3 bw3Var = new bw3(context, hvbVar);
        this.a = bw3Var;
        bw3Var.setLines(1);
        bw3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new z54(this)};
        bw3Var.setInputType(16384);
        bw3Var.setFilters(inputFilterArr);
        bw3Var.setTextSize(1, 16.0f);
        jwb.X(bw3Var, lvb.Le, hvbVar);
        jwb.G(bw3Var, lvb.Yc, hvbVar);
        jwb.C(bw3Var, lvb.lg, hvbVar);
        int i = lvb.Me;
        jwb.l(bw3Var, 34, i, hvbVar);
        jwb.D(bw3Var, i, hvbVar);
        jwb.l(bw3Var, 30, lvb.Ne, hvbVar);
        jwb.l(bw3Var, 36, lvb.mg, hvbVar);
        bw3Var.setBackground(null);
        bw3Var.setHint(ag6.M0(2131753462, null));
        bw3Var.addTextChangedListener(new c7(this, (byte) 22));
        bw3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        jwb.X(textView, lvb.j5, hvbVar);
        if (ag6.a0) {
            LinearLayout.LayoutParams t = j0f.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(bw3Var, t);
            addView(textView, j0f.t(-2, -2, 16, 0, 0, 20, 0));
            return;
        }
        addView(textView, j0f.t(-2, -2, 16, 20, 0, 0, 0));
        addView(bw3Var, j0f.t(-1, -2, 16, 36, 0, 20, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), 1073741824));
    }

    public void setAfterTextChangedListener(a64 a64Var) {
        this.c = a64Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
