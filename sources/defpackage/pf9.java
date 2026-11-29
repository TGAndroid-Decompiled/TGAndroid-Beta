package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class pf9 extends LinearLayout {
    public final TextView a;

    public pf9(Context context, wqb wqbVar) {
        super(context);
        setOrientation(1);
        df0 df0Var = new df0(context);
        df0Var.setImageDrawable(new q49(2131624315, hm.L(130.0f), hm.L(130.0f)));
        addView(df0Var, dve.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        asb.X(textView, brb.A6, wqbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, dve.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = hm.L(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
