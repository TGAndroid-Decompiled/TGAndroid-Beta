package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class j64 extends LinearLayout {
    public final jw3 a;
    public final TextView b;
    public i64 c;

    public j64(Context context, iwb iwbVar) {
        super(context);
        setOrientation(0);
        jw3 jw3Var = new jw3(context, iwbVar);
        this.a = jw3Var;
        jw3Var.setLines(1);
        jw3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new h64(this)};
        jw3Var.setInputType(16384);
        jw3Var.setFilters(inputFilterArr);
        jw3Var.setTextSize(1, 16.0f);
        lxb.X(jw3Var, nwb.Le, iwbVar);
        lxb.G(jw3Var, nwb.Yc, iwbVar);
        lxb.C(jw3Var, nwb.lg, iwbVar);
        int i = nwb.Me;
        lxb.l(jw3Var, 34, i, iwbVar);
        lxb.D(jw3Var, i, iwbVar);
        lxb.l(jw3Var, 30, nwb.Ne, iwbVar);
        lxb.l(jw3Var, 36, nwb.mg, iwbVar);
        jw3Var.setBackground(null);
        jw3Var.setHint(kh6.M0(2131753463, null));
        jw3Var.addTextChangedListener(new d7(this, (byte) 22));
        jw3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        lxb.X(textView, nwb.j5, iwbVar);
        if (kh6.a0) {
            LinearLayout.LayoutParams t = k1f.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(jw3Var, t);
            addView(textView, k1f.t(-2, -2, 16, 0, 0, 20, 0));
            return;
        }
        addView(textView, k1f.t(-2, -2, 16, 20, 0, 0, 0));
        addView(jw3Var, k1f.t(-1, -2, 16, 36, 0, 20, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
    }

    public void setAfterTextChangedListener(i64 i64Var) {
        this.c = i64Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
