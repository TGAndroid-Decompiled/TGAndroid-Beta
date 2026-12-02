package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class gi9 extends LinearLayout {
    public final TextView a;

    public gi9(Context context, stb stbVar) {
        super(context);
        setOrientation(1);
        af0 af0Var = new af0(context);
        af0Var.setImageDrawable(new l79(2131624317, ol.M(130.0f), ol.M(130.0f)));
        addView(af0Var, tye.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        vub.X(textView, xtb.A6, stbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, tye.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = ol.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
