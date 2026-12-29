package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class lm9 extends LinearLayout {
    public final TextView a;

    public lm9(Context context, ule uleVar) {
        super(context);
        setOrientation(1);
        cg0 cg0Var = new cg0(context);
        cg0Var.setImageDrawable(new ic9(2131624332, nm.M(130.0f), nm.M(130.0f)));
        addView(cg0Var, euh.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        ane.X(textView, yle.u6, uleVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, euh.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = nm.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
