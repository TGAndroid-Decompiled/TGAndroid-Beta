package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class mg9 extends LinearLayout {
    public final TextView a;

    public mg9(Context context, trb trbVar) {
        super(context);
        setOrientation(1);
        de0 de0Var = new de0(context);
        de0Var.setImageDrawable(new p59(2131624317, hl.M(130.0f), hl.M(130.0f)));
        addView(de0Var, rwe.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        vsb.X(textView, xrb.A6, trbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, rwe.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = hl.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
