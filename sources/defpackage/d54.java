package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class d54 extends LinearLayout {
    public final gv3 a;
    public final TextView b;
    public c54 c;

    public d54(Context context, wqb wqbVar) {
        super(context);
        setOrientation(0);
        gv3 gv3Var = new gv3(context, wqbVar);
        this.a = gv3Var;
        gv3Var.setLines(1);
        gv3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new b54(this)};
        gv3Var.setInputType(16384);
        gv3Var.setFilters(inputFilterArr);
        gv3Var.setTextSize(1, 16.0f);
        asb.X(gv3Var, brb.Le, wqbVar);
        asb.G(gv3Var, brb.Yc, wqbVar);
        asb.C(gv3Var, brb.lg, wqbVar);
        int i = brb.Me;
        asb.l(gv3Var, 34, i, wqbVar);
        asb.D(gv3Var, i, wqbVar);
        asb.l(gv3Var, 30, brb.Ne, wqbVar);
        asb.l(gv3Var, 36, brb.mg, wqbVar);
        gv3Var.setBackground(null);
        gv3Var.setHint(nd6.M0(2131753438, null));
        gv3Var.addTextChangedListener(new b7(this, (byte) 23));
        gv3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        asb.X(textView, brb.j5, wqbVar);
        if (nd6.a0) {
            LinearLayout.LayoutParams t = dve.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(gv3Var, t);
            addView(textView, dve.t(-2, -2, 16, 0, 0, 20, 0));
            return;
        }
        addView(textView, dve.t(-2, -2, 16, 20, 0, 0, 0));
        addView(gv3Var, dve.t(-1, -2, 16, 36, 0, 20, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), 1073741824));
    }

    public void setAfterTextChangedListener(c54 c54Var) {
        this.c = c54Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
