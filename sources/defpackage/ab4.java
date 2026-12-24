package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ab4 extends LinearLayout {
    public final t04 a;
    public final TextView b;
    public za4 c;

    public ab4(Context context, h8c h8cVar) {
        super(context);
        setOrientation(0);
        t04 t04Var = new t04(context, h8cVar);
        this.a = t04Var;
        t04Var.setLines(1);
        t04Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new ya4(this)};
        t04Var.setInputType(16384);
        t04Var.setFilters(inputFilterArr);
        t04Var.setTextSize(1, 16.0f);
        n9c.X(t04Var, l8c.Fe, h8cVar);
        n9c.G(t04Var, l8c.Sc, h8cVar);
        n9c.C(t04Var, l8c.fg, h8cVar);
        int i = l8c.Ge;
        n9c.l(t04Var, 34, i, h8cVar);
        n9c.D(t04Var, i, h8cVar);
        n9c.l(t04Var, 30, l8c.He, h8cVar);
        n9c.l(t04Var, 36, l8c.gg, h8cVar);
        t04Var.setBackground(null);
        t04Var.setHint(xo6.M0(2131753432, null));
        t04Var.addTextChangedListener(new d7(this, (byte) 22));
        t04Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        n9c.X(textView, l8c.d5, h8cVar);
        if (xo6.a0) {
            LinearLayout.LayoutParams t = mgf.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(t04Var, t);
            addView(textView, mgf.t(-2, -2, 16, 0, 0, 20, 0));
            return;
        }
        addView(textView, mgf.t(-2, -2, 16, 20, 0, 0, 0));
        addView(t04Var, mgf.t(-1, -2, 16, 36, 0, 20, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), 1073741824));
    }

    public void setAfterTextChangedListener(za4 za4Var) {
        this.c = za4Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
