package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class jx2 extends LinearLayout {
    public final af0 a;

    public jx2(Context context) {
        super(context);
        setOrientation(1);
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.setImageDrawable(new ye6(af0Var, "m418 282.6c13.4-21.1 20.2-44.9 20.2-70.8 0-88.3-79.8-175.3-178.9-175.3-100.1 0-178.9 88-178.9 175.3 0 46.6 16.9 73.1 29.1 86.1-19.3 23.4-30.9 52.3-34.6 86.1-2.5 22.7 3.2 41.4 17.4 57.3 14.3 16 51.7 35 148.1 35 41.2 0 119.9-5.3 156.7-18.3 49.5-17.4 59.2-41.1 59.2-76.2 0-41.5-12.9-74.8-38.3-99.2z", ol.M(110.0f), ol.M(110.0f)));
        if (!ol.P1()) {
            addView(af0Var, sye.r(110, 110, 49));
        }
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        uub.X(textView, wtb.G6, null);
        textView.setGravity(1);
        textView.setText(of6.M0(2131747937, null));
        textView.setTypeface(ol.o());
        addView(textView, sye.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        uub.X(textView2, wtb.c7, null);
        textView2.setGravity(1);
        textView2.setText(of6.M0(2131747936, null));
        textView2.setMaxWidth(ol.M(260.0f));
        textView2.setLineSpacing(ol.M(2.0f), 1.0f);
        addView(textView2, sye.t(-2, -2, 49, 0, 0, 0, 19));
        a61 a61Var = new a61(null, context, true);
        a61Var.setUseWrapContent(true);
        a61Var.f();
        a61Var.setPadding(ol.M(28.0f), 0, ol.M(28.0f), 0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new mo2(2131231137, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) of6.M0(2131748026, null));
        a61Var.i(spannableStringBuilder, false, true);
        addView(a61Var, sye.r(-2, 44, 49));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.setImageDrawable(new k79(2131624317, ol.M(110.0f), ol.M(110.0f)));
    }
}
