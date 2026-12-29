package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;
public class a41 extends k31 {
    public final cg0 a;
    public final TextView b;

    public a41(Context context, ule uleVar) {
        super(context, uleVar);
        cg0 cg0Var = new cg0(getContext());
        this.a = cg0Var;
        TextView textView = new TextView(getContext());
        this.b = textView;
        addView(cg0Var, euh.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        ane.X(textView, yle.qj, uleVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, euh.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
