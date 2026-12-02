package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class a64 extends LinearLayout {
    public final zv3 a;
    public final TextView b;
    public z54 c;

    public a64(Context context, stb stbVar) {
        super(context);
        setOrientation(0);
        zv3 zv3Var = new zv3(context, stbVar);
        this.a = zv3Var;
        zv3Var.setLines(1);
        zv3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new y54(this)};
        zv3Var.setInputType(16384);
        zv3Var.setFilters(inputFilterArr);
        zv3Var.setTextSize(1, 16.0f);
        vub.X(zv3Var, xtb.Le, stbVar);
        vub.G(zv3Var, xtb.Yc, stbVar);
        vub.C(zv3Var, xtb.lg, stbVar);
        int i = xtb.Me;
        vub.l(zv3Var, 34, i, stbVar);
        vub.D(zv3Var, i, stbVar);
        vub.l(zv3Var, 30, xtb.Ne, stbVar);
        vub.l(zv3Var, 36, xtb.mg, stbVar);
        zv3Var.setBackground(null);
        zv3Var.setHint(pf6.M0(2131753462, null));
        zv3Var.addTextChangedListener(new b7(this, (byte) 22));
        zv3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        vub.X(textView, xtb.j5, stbVar);
        if (pf6.a0) {
            LinearLayout.LayoutParams t = tye.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(zv3Var, t);
            addView(textView, tye.t(-2, -2, 16, 0, 0, 20, 0));
            return;
        }
        addView(textView, tye.t(-2, -2, 16, 20, 0, 0, 0));
        addView(zv3Var, tye.t(-1, -2, 16, 36, 0, 20, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), 1073741824));
    }

    public void setAfterTextChangedListener(z54 z54Var) {
        this.c = z54Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
