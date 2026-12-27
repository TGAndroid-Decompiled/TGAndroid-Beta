package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ua4 extends LinearLayout {
    public final o04 a;
    public final TextView b;
    public ta4 c;

    public ua4(Context context, krd krdVar) {
        super(context);
        setOrientation(0);
        o04 o04Var = new o04(context, krdVar);
        this.a = o04Var;
        o04Var.setLines(1);
        o04Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new sa4(this)};
        o04Var.setInputType(16384);
        o04Var.setFilters(inputFilterArr);
        o04Var.setTextSize(1, 16.0f);
        qsd.X(o04Var, ord.Fe, krdVar);
        qsd.G(o04Var, ord.Sc, krdVar);
        qsd.C(o04Var, ord.fg, krdVar);
        int i = ord.Ge;
        qsd.l(o04Var, 34, i, krdVar);
        qsd.D(o04Var, i, krdVar);
        qsd.l(o04Var, 30, ord.He, krdVar);
        qsd.l(o04Var, 36, ord.gg, krdVar);
        o04Var.setBackground(null);
        o04Var.setHint(qo6.M0(2131753432, null));
        o04Var.addTextChangedListener(new d7(this, (byte) 22));
        o04Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        qsd.X(textView, ord.d5, krdVar);
        if (qo6.a0) {
            LinearLayout.LayoutParams t = tzg.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(o04Var, t);
            addView(textView, tzg.t(-2, -2, 16, 0, 0, 20, 0));
            return;
        }
        addView(textView, tzg.t(-2, -2, 16, 20, 0, 0, 0));
        addView(o04Var, tzg.t(-1, -2, 16, 36, 0, 20, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), 1073741824));
    }

    public void setAfterTextChangedListener(ta4 ta4Var) {
        this.c = ta4Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
