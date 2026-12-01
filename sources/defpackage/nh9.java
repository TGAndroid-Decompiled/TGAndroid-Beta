package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class nh9 extends LinearLayout {
    public final TextView a;

    public nh9(Context context, vsb vsbVar) {
        super(context);
        setOrientation(1);
        ne0 ne0Var = new ne0(context);
        ne0Var.setImageDrawable(new o69(2131624317, gl.M(130.0f), gl.M(130.0f)));
        addView(ne0Var, rxe.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        xtb.X(textView, zsb.A6, vsbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, rxe.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = gl.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
