package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class s59 extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final j69 c;

    public s59(j69 j69Var, Context context) {
        super(context);
        this.c = j69Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(j69Var.y);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pl.o());
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(16);
        addView(textView, j0f.d(-1, -1.0f, 51, 15.0f, 8.0f, 15.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 13.0f);
        textView2.setTypeface(pl.o());
        textView2.setGravity(17);
        textView2.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
        textView2.setText(ag6.M0(2131743472, null));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(620756991);
        gradientDrawable.setCornerRadius(pl.M(13.0f));
        textView2.setBackground(gradientDrawable);
        textView2.setOnClickListener(new au8(this, (byte) 6));
        addView(textView2, j0f.d(-2, 26.0f, 21, 0.0f, 4.0f, 12.0f, 0.0f));
    }
}
