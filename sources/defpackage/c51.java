package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;
public class c51 extends l41 {
    public final vg0 a;
    public final TextView b;

    public c51(Context context, krd krdVar) {
        super(context, krdVar);
        vg0 vg0Var = new vg0(getContext());
        this.a = vg0Var;
        TextView textView = new TextView(getContext());
        this.b = textView;
        addView(vg0Var, tzg.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        qsd.X(textView, ord.qj, krdVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, tzg.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
