package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;
public class i51 extends r41 {
    public final yg0 a;
    public final TextView b;

    public i51(Context context, h8c h8cVar) {
        super(context, h8cVar);
        yg0 yg0Var = new yg0(getContext());
        this.a = yg0Var;
        TextView textView = new TextView(getContext());
        this.b = textView;
        addView(yg0Var, mgf.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        n9c.X(textView, l8c.qj, h8cVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, mgf.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
