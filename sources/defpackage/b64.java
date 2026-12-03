package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class b64 extends LinearLayout {
    public final aw3 a;
    public final TextView b;
    public a64 c;

    public b64(Context context, stb stbVar) {
        super(context);
        setOrientation(0);
        aw3 aw3Var = new aw3(context, stbVar);
        this.a = aw3Var;
        aw3Var.setLines(1);
        aw3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new z54(this)};
        aw3Var.setInputType(16384);
        aw3Var.setFilters(inputFilterArr);
        aw3Var.setTextSize(1, 16.0f);
        uub.X(aw3Var, wtb.Le, stbVar);
        uub.G(aw3Var, wtb.Yc, stbVar);
        uub.C(aw3Var, wtb.lg, stbVar);
        int i = wtb.Me;
        uub.l(aw3Var, 34, i, stbVar);
        uub.D(aw3Var, i, stbVar);
        uub.l(aw3Var, 30, wtb.Ne, stbVar);
        uub.l(aw3Var, 36, wtb.mg, stbVar);
        aw3Var.setBackground(null);
        aw3Var.setHint(qf6.M0(2131753462, null));
        aw3Var.addTextChangedListener(new b7(this, (byte) 22));
        aw3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        uub.X(textView, wtb.j5, stbVar);
        if (qf6.a0) {
            LinearLayout.LayoutParams t = sye.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(aw3Var, t);
            addView(textView, sye.t(-2, -2, 16, 0, 0, 20, 0));
            return;
        }
        addView(textView, sye.t(-2, -2, 16, 20, 0, 0, 0));
        addView(aw3Var, sye.t(-1, -2, 16, 36, 0, 20, 0));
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
