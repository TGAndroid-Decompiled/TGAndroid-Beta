package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class et9 extends LinearLayout {
    public final TextView a;

    public et9(Context context, z6c z6cVar) {
        super(context);
        setOrientation(1);
        yg0 yg0Var = new yg0(context);
        yg0Var.setImageDrawable(new vi9(2131624332, cn.M(130.0f), cn.M(130.0f)));
        addView(yg0Var, eff.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        f8c.X(textView, d7c.u6, z6cVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, eff.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = cn.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
