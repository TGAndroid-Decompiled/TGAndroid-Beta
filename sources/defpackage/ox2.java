package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ox2 extends LinearLayout {
    public final gf0 a;

    public ox2(Context context) {
        super(context);
        setOrientation(1);
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        gf0Var.setImageDrawable(new pf6(gf0Var, "m418 282.6c13.4-21.1 20.2-44.9 20.2-70.8 0-88.3-79.8-175.3-178.9-175.3-100.1 0-178.9 88-178.9 175.3 0 46.6 16.9 73.1 29.1 86.1-19.3 23.4-30.9 52.3-34.6 86.1-2.5 22.7 3.2 41.4 17.4 57.3 14.3 16 51.7 35 148.1 35 41.2 0 119.9-5.3 156.7-18.3 49.5-17.4 59.2-41.1 59.2-76.2 0-41.5-12.9-74.8-38.3-99.2z", ul.M(110.0f), ul.M(110.0f)));
        if (!ul.Q1()) {
            addView(gf0Var, n0f.r(110, 110, 49));
        }
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        qwb.X(textView, svb.G6, null);
        textView.setGravity(1);
        textView.setText(fg6.M0(2131747898, null));
        textView.setTypeface(ul.o());
        addView(textView, n0f.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        qwb.X(textView2, svb.c7, null);
        textView2.setGravity(1);
        textView2.setText(fg6.M0(2131747897, null));
        textView2.setMaxWidth(ul.M(260.0f));
        textView2.setLineSpacing(ul.M(2.0f), 1.0f);
        addView(textView2, n0f.t(-2, -2, 49, 0, 0, 0, 19));
        g61 g61Var = new g61(null, context, true);
        g61Var.setUseWrapContent(true);
        g61Var.f();
        g61Var.setPadding(ul.M(28.0f), 0, ul.M(28.0f), 0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new ro2(2131231137, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) fg6.M0(2131748027, null));
        g61Var.i(spannableStringBuilder, false, true);
        addView(g61Var, n0f.r(-2, 44, 49));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.setImageDrawable(new d99(2131624318, ul.M(110.0f), ul.M(110.0f)));
    }
}
