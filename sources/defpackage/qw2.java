package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class qw2 extends LinearLayout {
    public final ne0 a;

    public qw2(Context context) {
        super(context);
        setOrientation(1);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setImageDrawable(new ee6(ne0Var, "m418 282.6c13.4-21.1 20.2-44.9 20.2-70.8 0-88.3-79.8-175.3-178.9-175.3-100.1 0-178.9 88-178.9 175.3 0 46.6 16.9 73.1 29.1 86.1-19.3 23.4-30.9 52.3-34.6 86.1-2.5 22.7 3.2 41.4 17.4 57.3 14.3 16 51.7 35 148.1 35 41.2 0 119.9-5.3 156.7-18.3 49.5-17.4 59.2-41.1 59.2-76.2 0-41.5-12.9-74.8-38.3-99.2z", gl.M(110.0f), gl.M(110.0f)));
        if (!gl.P1()) {
            addView(ne0Var, rxe.r(110, 110, 49));
        }
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        xtb.X(textView, zsb.G6, null);
        textView.setGravity(1);
        textView.setText(ue6.M0(2131747942, null));
        textView.setTypeface(gl.o());
        addView(textView, rxe.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        xtb.X(textView2, zsb.c7, null);
        textView2.setGravity(1);
        textView2.setText(ue6.M0(2131747941, null));
        textView2.setMaxWidth(gl.M(260.0f));
        textView2.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView2, rxe.t(-2, -2, 49, 0, 0, 0, 19));
        o51 o51Var = new o51(null, context, true);
        o51Var.setUseWrapContent(true);
        o51Var.f();
        o51Var.setPadding(gl.M(28.0f), 0, gl.M(28.0f), 0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new zn2(2131231137, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) ue6.M0(2131748029, null));
        o51Var.i(spannableStringBuilder, false, true);
        addView(o51Var, rxe.r(-2, 44, 49));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.setImageDrawable(new o69(2131624317, gl.M(110.0f), gl.M(110.0f)));
    }
}
