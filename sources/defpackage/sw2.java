package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class sw2 extends LinearLayout {
    public final df0 a;

    public sw2(Context context) {
        super(context);
        setOrientation(1);
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.setImageDrawable(new yc6(df0Var, "m418 282.6c13.4-21.1 20.2-44.9 20.2-70.8 0-88.3-79.8-175.3-178.9-175.3-100.1 0-178.9 88-178.9 175.3 0 46.6 16.9 73.1 29.1 86.1-19.3 23.4-30.9 52.3-34.6 86.1-2.5 22.7 3.2 41.4 17.4 57.3 14.3 16 51.7 35 148.1 35 41.2 0 119.9-5.3 156.7-18.3 49.5-17.4 59.2-41.1 59.2-76.2 0-41.5-12.9-74.8-38.3-99.2z", hm.L(110.0f), hm.L(110.0f)));
        if (!hm.O1()) {
            addView(df0Var, dve.r(110, 110, 49));
        }
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        asb.X(textView, brb.G6, null);
        textView.setGravity(1);
        textView.setText(nd6.M0(2131747918, null));
        textView.setTypeface(hm.o());
        addView(textView, dve.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        asb.X(textView2, brb.c7, null);
        textView2.setGravity(1);
        textView2.setText(nd6.M0(2131747917, null));
        textView2.setMaxWidth(hm.L(260.0f));
        textView2.setLineSpacing(hm.L(2.0f), 1.0f);
        addView(textView2, dve.t(-2, -2, 49, 0, 0, 0, 19));
        c61 c61Var = new c61(null, context, true);
        c61Var.setUseWrapContent(true);
        c61Var.f();
        c61Var.setPadding(hm.L(28.0f), 0, hm.L(28.0f), 0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new do2(2131231135, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) nd6.M0(2131748005, null));
        c61Var.i(spannableStringBuilder, false, true);
        addView(c61Var, dve.r(-2, 44, 49));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.setImageDrawable(new q49(2131624315, hm.L(110.0f), hm.L(110.0f)));
    }
}
