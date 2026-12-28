package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ix2 extends LinearLayout {
    public final cg0 a;

    public ix2(Context context) {
        super(context);
        setOrientation(1);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setImageDrawable(new uh6(cg0Var, "m418 282.6c13.4-21.1 20.2-44.9 20.2-70.8 0-88.3-79.8-175.3-178.9-175.3-100.1 0-178.9 88-178.9 175.3 0 46.6 16.9 73.1 29.1 86.1-19.3 23.4-30.9 52.3-34.6 86.1-2.5 22.7 3.2 41.4 17.4 57.3 14.3 16 51.7 35 148.1 35 41.2 0 119.9-5.3 156.7-18.3 49.5-17.4 59.2-41.1 59.2-76.2 0-41.5-12.9-74.8-38.3-99.2z", nm.M(110.0f), nm.M(110.0f)));
        if (!nm.S1()) {
            addView(cg0Var, nqh.r(110, 110, 49));
        }
        TextView k = g59.k(context, 1, 20.0f);
        cke.X(k, aje.A6, null);
        k.setGravity(1);
        k.setText(ki6.M0(2131747788, null));
        k.setTypeface(nm.o());
        addView(k, nqh.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        cke.X(textView, aje.W6, null);
        textView.setGravity(1);
        textView.setText(ki6.M0(2131747787, null));
        textView.setMaxWidth(nm.M(260.0f));
        textView.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView, nqh.t(-2, -2, 49, 0, 0, 0, 19));
        v61 v61Var = new v61(null, context, true);
        v61Var.setUseWrapContent(true);
        v61Var.f();
        v61Var.setPadding(nm.M(28.0f), 0, nm.M(28.0f), 0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new so2(2131231138, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) ki6.M0(2131747917, null));
        v61Var.i(spannableStringBuilder, false, true);
        addView(v61Var, nqh.r(-2, 44, 49));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.setImageDrawable(new pa9(2131624332, nm.M(110.0f), nm.M(110.0f)));
    }
}
