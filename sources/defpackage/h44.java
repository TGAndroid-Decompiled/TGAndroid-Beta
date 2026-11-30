package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class h44 extends LinearLayout {
    public final hu3 a;
    public final TextView b;
    public g44 c;

    public h44(Context context, kqb kqbVar) {
        super(context);
        setOrientation(0);
        hu3 hu3Var = new hu3(context, kqbVar);
        this.a = hu3Var;
        hu3Var.setLines(1);
        hu3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new f44(this)};
        hu3Var.setInputType(16384);
        hu3Var.setFilters(inputFilterArr);
        hu3Var.setTextSize(1, 16.0f);
        nrb.X(hu3Var, pqb.Le, kqbVar);
        nrb.G(hu3Var, pqb.Yc, kqbVar);
        nrb.C(hu3Var, pqb.lg, kqbVar);
        int i = pqb.Me;
        nrb.l(hu3Var, 34, i, kqbVar);
        nrb.D(hu3Var, i, kqbVar);
        nrb.l(hu3Var, 30, pqb.Ne, kqbVar);
        nrb.l(hu3Var, 36, pqb.mg, kqbVar);
        hu3Var.setBackground(null);
        hu3Var.setHint(sc6.M0(2131753462, null));
        hu3Var.addTextChangedListener(new b7(this, (byte) 22));
        hu3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        nrb.X(textView, pqb.j5, kqbVar);
        if (sc6.a0) {
            LinearLayout.LayoutParams t = que.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(hu3Var, t);
            addView(textView, que.t(-2, -2, 16, 0, 0, 20, 0));
            return;
        }
        addView(textView, que.t(-2, -2, 16, 20, 0, 0, 0));
        addView(hu3Var, que.t(-1, -2, 16, 36, 0, 20, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), 1073741824));
    }

    public void setAfterTextChangedListener(g44 g44Var) {
        this.c = g44Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
