package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class g54 extends LinearLayout {
    public final gv3 a;
    public final TextView b;
    public f54 c;

    public g54(Context context, ysb ysbVar) {
        super(context);
        setOrientation(0);
        gv3 gv3Var = new gv3(context, ysbVar);
        this.a = gv3Var;
        gv3Var.setLines(1);
        gv3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new e54(this)};
        gv3Var.setInputType(16384);
        gv3Var.setFilters(inputFilterArr);
        gv3Var.setTextSize(1, 16.0f);
        aub.X(gv3Var, ctb.Le, ysbVar);
        aub.G(gv3Var, ctb.Yc, ysbVar);
        aub.C(gv3Var, ctb.lg, ysbVar);
        int i = ctb.Me;
        aub.l(gv3Var, 34, i, ysbVar);
        aub.D(gv3Var, i, ysbVar);
        aub.l(gv3Var, 30, ctb.Ne, ysbVar);
        aub.l(gv3Var, 36, ctb.mg, ysbVar);
        gv3Var.setBackground(null);
        gv3Var.setHint(ve6.M0(2131753462, null));
        gv3Var.addTextChangedListener(new b7(this, (byte) 22));
        gv3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        aub.X(textView, ctb.j5, ysbVar);
        if (ve6.a0) {
            LinearLayout.LayoutParams t = uxe.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(gv3Var, t);
            addView(textView, uxe.t(-2, -2, 16, 0, 0, 20, 0));
            return;
        }
        addView(textView, uxe.t(-2, -2, 16, 20, 0, 0, 0));
        addView(gv3Var, uxe.t(-1, -2, 16, 36, 0, 20, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), 1073741824));
    }

    public void setAfterTextChangedListener(f54 f54Var) {
        this.c = f54Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
