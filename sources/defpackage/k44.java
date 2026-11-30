package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class k44 extends LinearLayout {
    public final lu3 a;
    public final TextView b;
    public j44 c;

    public k44(Context context, trb trbVar) {
        super(context);
        setOrientation(0);
        lu3 lu3Var = new lu3(context, trbVar);
        this.a = lu3Var;
        lu3Var.setLines(1);
        lu3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new i44(this)};
        lu3Var.setInputType(16384);
        lu3Var.setFilters(inputFilterArr);
        lu3Var.setTextSize(1, 16.0f);
        vsb.X(lu3Var, xrb.Le, trbVar);
        vsb.G(lu3Var, xrb.Yc, trbVar);
        vsb.C(lu3Var, xrb.lg, trbVar);
        int i = xrb.Me;
        vsb.l(lu3Var, 34, i, trbVar);
        vsb.D(lu3Var, i, trbVar);
        vsb.l(lu3Var, 30, xrb.Ne, trbVar);
        vsb.l(lu3Var, 36, xrb.mg, trbVar);
        lu3Var.setBackground(null);
        lu3Var.setHint(xd6.M0(2131753462, null));
        lu3Var.addTextChangedListener(new b7(this, (byte) 22));
        lu3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        vsb.X(textView, xrb.j5, trbVar);
        if (xd6.a0) {
            LinearLayout.LayoutParams t = rwe.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(lu3Var, t);
            addView(textView, rwe.t(-2, -2, 16, 0, 0, 20, 0));
            return;
        }
        addView(textView, rwe.t(-2, -2, 16, 20, 0, 0, 0));
        addView(lu3Var, rwe.t(-1, -2, 16, 36, 0, 20, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), 1073741824));
    }

    public void setAfterTextChangedListener(j44 j44Var) {
        this.c = j44Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
