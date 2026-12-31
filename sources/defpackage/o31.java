package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;
public class o31 extends y21 {
    public final wf0 a;
    public final TextView b;

    public o31(Context context, wue wueVar) {
        super(context, wueVar);
        wf0 wf0Var = new wf0(getContext());
        this.a = wf0Var;
        TextView textView = new TextView(getContext());
        this.b = textView;
        addView(wf0Var, g2i.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        bwe.X(textView, ave.qj, wueVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, g2i.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
