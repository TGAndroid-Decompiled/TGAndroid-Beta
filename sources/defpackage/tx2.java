package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class tx2 extends LinearLayout {
    public final lf0 a;

    public tx2(Context context) {
        super(context);
        setOrientation(1);
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setImageDrawable(new ug6(lf0Var, "m418 282.6c13.4-21.1 20.2-44.9 20.2-70.8 0-88.3-79.8-175.3-178.9-175.3-100.1 0-178.9 88-178.9 175.3 0 46.6 16.9 73.1 29.1 86.1-19.3 23.4-30.9 52.3-34.6 86.1-2.5 22.7 3.2 41.4 17.4 57.3 14.3 16 51.7 35 148.1 35 41.2 0 119.9-5.3 156.7-18.3 49.5-17.4 59.2-41.1 59.2-76.2 0-41.5-12.9-74.8-38.3-99.2z", bm.M(110.0f), bm.M(110.0f)));
        if (!bm.R1()) {
            addView(lf0Var, k1f.r(110, 110, 49));
        }
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        lxb.X(textView, nwb.G6, null);
        textView.setGravity(1);
        textView.setText(kh6.M0(2131747889, null));
        textView.setTypeface(bm.o());
        addView(textView, k1f.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        lxb.X(textView2, nwb.c7, null);
        textView2.setGravity(1);
        textView2.setText(kh6.M0(2131747888, null));
        textView2.setMaxWidth(bm.M(260.0f));
        textView2.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView2, k1f.t(-2, -2, 49, 0, 0, 0, 19));
        l61 l61Var = new l61(null, context, true);
        l61Var.setUseWrapContent(true);
        l61Var.f();
        l61Var.setPadding(bm.M(28.0f), 0, bm.M(28.0f), 0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new wo2(2131231137, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) kh6.M0(2131748018, null));
        l61Var.i(spannableStringBuilder, false, true);
        addView(l61Var, k1f.r(-2, 44, 49));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.setImageDrawable(new ia9(2131624318, bm.M(110.0f), bm.M(110.0f)));
    }
}
