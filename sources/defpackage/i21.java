package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;
public class i21 extends r11 {
    public final de0 a;
    public final TextView b;

    public i21(Context context, kqb kqbVar) {
        super(context, kqbVar);
        de0 de0Var = new de0(getContext());
        this.a = de0Var;
        TextView textView = new TextView(getContext());
        this.b = textView;
        addView(de0Var, que.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        nrb.X(textView, pqb.yj, kqbVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, que.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
