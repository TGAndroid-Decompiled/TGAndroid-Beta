package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class mj9 extends LinearLayout {
    public final TextView a;

    public mj9(Context context, hvb hvbVar) {
        super(context);
        setOrientation(1);
        bf0 bf0Var = new bf0(context);
        bf0Var.setImageDrawable(new u89(2131624317, pl.M(130.0f), pl.M(130.0f)));
        addView(bf0Var, j0f.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        jwb.X(textView, lvb.A6, hvbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, j0f.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = pl.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
