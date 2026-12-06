package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class b69 extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final s69 c;

    public b69(s69 s69Var, Context context) {
        super(context);
        this.c = s69Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(s69Var.y);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(ul.o());
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(16);
        addView(textView, n0f.d(-1, -1.0f, 51, 15.0f, 8.0f, 15.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 13.0f);
        textView2.setTypeface(ul.o());
        textView2.setGravity(17);
        textView2.setPadding(ul.M(10.0f), 0, ul.M(10.0f), 0);
        textView2.setText(fg6.M0(2131743473, null));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(620756991);
        gradientDrawable.setCornerRadius(ul.M(13.0f));
        textView2.setBackground(gradientDrawable);
        textView2.setOnClickListener(new gu8(this, (byte) 6));
        addView(textView2, n0f.d(-2, 26.0f, 21, 0.0f, 4.0f, 12.0f, 0.0f));
    }
}
