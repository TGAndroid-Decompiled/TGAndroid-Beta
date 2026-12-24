package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class k03 extends LinearLayout {
    public final yg0 a;

    public k03(Context context) {
        super(context);
        setOrientation(1);
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setImageDrawable(new ho6(yg0Var, "m418 282.6c13.4-21.1 20.2-44.9 20.2-70.8 0-88.3-79.8-175.3-178.9-175.3-100.1 0-178.9 88-178.9 175.3 0 46.6 16.9 73.1 29.1 86.1-19.3 23.4-30.9 52.3-34.6 86.1-2.5 22.7 3.2 41.4 17.4 57.3 14.3 16 51.7 35 148.1 35 41.2 0 119.9-5.3 156.7-18.3 49.5-17.4 59.2-41.1 59.2-76.2 0-41.5-12.9-74.8-38.3-99.2z", cn.M(110.0f), cn.M(110.0f)));
        if (!cn.S1()) {
            addView(yg0Var, mgf.r(110, 110, 49));
        }
        TextView k = dg9.k(context, 1, 20.0f);
        n9c.X(k, l8c.A6, null);
        k.setGravity(1);
        k.setText(xo6.M0(2131747785, null));
        k.setTypeface(cn.o());
        addView(k, mgf.t(-2, -2, 49, 0, 15, 0, 7));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        n9c.X(textView, l8c.W6, null);
        textView.setGravity(1);
        textView.setText(xo6.M0(2131747784, null));
        textView.setMaxWidth(cn.M(260.0f));
        textView.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView, mgf.t(-2, -2, 49, 0, 0, 0, 19));
        f81 f81Var = new f81(null, context, true);
        f81Var.setUseWrapContent(true);
        f81Var.f();
        f81Var.setPadding(cn.M(28.0f), 0, cn.M(28.0f), 0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
        spannableStringBuilder.setSpan(new pr2(2131231138, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) xo6.M0(2131747914, null));
        f81Var.i(spannableStringBuilder, false, true);
        addView(f81Var, mgf.r(-2, 44, 49));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.setImageDrawable(new vj9(2131624332, cn.M(110.0f), cn.M(110.0f)));
    }
}
