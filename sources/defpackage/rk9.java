package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class rk9 extends LinearLayout {
    public final TextView a;

    public rk9(Context context, iwb iwbVar) {
        super(context);
        setOrientation(1);
        lf0 lf0Var = new lf0(context);
        lf0Var.setImageDrawable(new ia9(2131624318, bm.M(130.0f), bm.M(130.0f)));
        addView(lf0Var, k1f.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        lxb.X(textView, nwb.A6, iwbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, k1f.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = bm.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
