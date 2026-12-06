package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;
public class l31 extends u21 {
    public final gf0 a;
    public final TextView b;

    public l31(Context context, nvb nvbVar) {
        super(context, nvbVar);
        gf0 gf0Var = new gf0(getContext());
        this.a = gf0Var;
        TextView textView = new TextView(getContext());
        this.b = textView;
        addView(gf0Var, n0f.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
        qwb.X(textView, svb.wj, nvbVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, n0f.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
