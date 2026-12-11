package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class jk9 extends LinearLayout {
    public final TextView a;

    public jk9(Context context, ewb ewbVar) {
        super(context);
        setOrientation(1);
        lf0 lf0Var = new lf0(context);
        lf0Var.setImageDrawable(new z99(2131624318, am.M(130.0f), am.M(130.0f)));
        addView(lf0Var, b1f.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        hxb.X(textView, jwb.A6, ewbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, b1f.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = am.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
