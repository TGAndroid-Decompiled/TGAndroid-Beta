package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class og9 extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final fh9 c;

    public og9(fh9 fh9Var, Context context) {
        super(context);
        this.c = fh9Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(fh9Var.y);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(an.o());
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(16);
        addView(textView, tzg.d(-1, -1.0f, 51, 15.0f, 8.0f, 15.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 13.0f);
        textView2.setTypeface(an.o());
        textView2.setGravity(17);
        textView2.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        textView2.setText(qo6.M0(2131743325, null));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(620756991);
        gradientDrawable.setCornerRadius(an.M(13.0f));
        textView2.setBackground(gradientDrawable);
        textView2.setOnClickListener(new pz8(this, (byte) 12));
        addView(textView2, tzg.d(-2, 26.0f, 21, 0.0f, 4.0f, 12.0f, 0.0f));
    }
}
