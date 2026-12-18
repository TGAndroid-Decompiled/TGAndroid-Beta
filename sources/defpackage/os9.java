package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class os9 extends LinearLayout {
    public final TextView a;

    public os9(Context context, f6c f6cVar) {
        super(context);
        setOrientation(1);
        xf0 xf0Var = new xf0(context);
        xf0Var.setImageDrawable(new bi9(2131624331, cm.M(130.0f), cm.M(130.0f)));
        addView(xf0Var, zdf.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        m7c.X(textView, j6c.u6, f6cVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, zdf.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = cm.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
