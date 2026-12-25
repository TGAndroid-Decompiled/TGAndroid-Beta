package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;
public class g51 extends p41 {
    public final yg0 a;
    public final TextView b;

    public g51(Context context, z6c z6cVar) {
        super(context, z6cVar);
        yg0 yg0Var = new yg0(getContext());
        this.a = yg0Var;
        TextView textView = new TextView(getContext());
        this.b = textView;
        addView(yg0Var, eff.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        f8c.X(textView, d7c.qj, z6cVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, eff.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
