package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class c03 extends LinearLayout {
    public final vg0 a;

    public c03(Context context) {
        super(context);
        setOrientation(1);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setImageDrawable(new ao6(vg0Var, "m418 282.6c13.4-21.1 20.2-44.9 20.2-70.8 0-88.3-79.8-175.3-178.9-175.3-100.1 0-178.9 88-178.9 175.3 0 46.6 16.9 73.1 29.1 86.1-19.3 23.4-30.9 52.3-34.6 86.1-2.5 22.7 3.2 41.4 17.4 57.3 14.3 16 51.7 35 148.1 35 41.2 0 119.9-5.3 156.7-18.3 49.5-17.4 59.2-41.1 59.2-76.2 0-41.5-12.9-74.8-38.3-99.2z", an.M(110.0f), an.M(110.0f)));
        if (!an.S1()) {
            addView(vg0Var, tzg.r(110, 110, 49));
        }
        TextView k = de9.k(context, 1, 20.0f);
        qsd.X(k, ord.A6, null);
        k.setGravity(1);
        k.setText(qo6.M0(2131747788, null));
        k.setTypeface(an.o());
        addView(k, tzg.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        qsd.X(textView, ord.W6, null);
        textView.setGravity(1);
        textView.setText(qo6.M0(2131747787, null));
        textView.setMaxWidth(an.M(260.0f));
        textView.setLineSpacing(an.M(2.0f), 1.0f);
        addView(textView, tzg.t(-2, -2, 49, 0, 0, 0, 19));
        z71 z71Var = new z71(null, context, true);
        z71Var.setUseWrapContent(true);
        z71Var.f();
        z71Var.setPadding(an.M(28.0f), 0, an.M(28.0f), 0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new hr2(2131231138, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) qo6.M0(2131747917, null));
        z71Var.i(spannableStringBuilder, false, true);
        addView(z71Var, tzg.r(-2, 44, 49));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.setImageDrawable(new qj9(2131624332, an.M(110.0f), an.M(110.0f)));
    }
}
