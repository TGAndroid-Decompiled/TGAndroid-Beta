package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class hz2 extends LinearLayout {
    public final xf0 a;

    public hz2(Context context) {
        super(context);
        setOrientation(1);
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        xf0Var.setImageDrawable(new ym6(xf0Var, "m418 282.6c13.4-21.1 20.2-44.9 20.2-70.8 0-88.3-79.8-175.3-178.9-175.3-100.1 0-178.9 88-178.9 175.3 0 46.6 16.9 73.1 29.1 86.1-19.3 23.4-30.9 52.3-34.6 86.1-2.5 22.7 3.2 41.4 17.4 57.3 14.3 16 51.7 35 148.1 35 41.2 0 119.9-5.3 156.7-18.3 49.5-17.4 59.2-41.1 59.2-76.2 0-41.5-12.9-74.8-38.3-99.2z", cm.M(110.0f), cm.M(110.0f)));
        if (!cm.R1()) {
            addView(xf0Var, zdf.r(110, 110, 49));
        }
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        m7c.X(textView, j6c.A6, null);
        textView.setGravity(1);
        textView.setText(on6.M0(2131747829, null));
        textView.setTypeface(cm.o());
        addView(textView, zdf.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        m7c.X(textView2, j6c.W6, null);
        textView2.setGravity(1);
        textView2.setText(on6.M0(2131747828, null));
        textView2.setMaxWidth(cm.M(260.0f));
        textView2.setLineSpacing(cm.M(2.0f), 1.0f);
        addView(textView2, zdf.t(-2, -2, 49, 0, 0, 0, 19));
        f71 f71Var = new f71(null, context, true);
        f71Var.setUseWrapContent(true);
        f71Var.f();
        f71Var.setPadding(cm.M(28.0f), 0, cm.M(28.0f), 0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new mq2(2131231137, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) on6.M0(2131747958, null));
        f71Var.i(spannableStringBuilder, false, true);
        addView(f71Var, zdf.r(-2, 44, 49));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.setImageDrawable(new bi9(2131624331, cm.M(110.0f), cm.M(110.0f)));
    }
}
