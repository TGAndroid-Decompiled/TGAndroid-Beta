package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class d05 extends LinearLayout {
    public final yz4 a;
    public final lf0 b;
    public final f05 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final g05 h;

    public d05(g05 g05Var, Context context) {
        super(context);
        int i;
        this.h = g05Var;
        setOrientation(0);
        setGravity(16);
        setOutlineProvider(null);
        Object obj = g05.N1;
        ewb ewbVar = g05Var.H0;
        int i2 = g05Var.x1;
        yz4 yz4Var = new yz4(context, ewbVar);
        this.a = yz4Var;
        addView(yz4Var, b1f.t(18, 18, 16, 20, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        byte b = g05Var.h1;
        if (b == 3) {
            i = 24;
        } else {
            i = 28;
        }
        frameLayout.addView(lf0Var, b1f.e(i, i, 17));
        f05 f05Var = new f05(context);
        this.c = f05Var;
        frameLayout.addView(f05Var, b1f.e(24, 24, 17));
        if (b == 3) {
            lf0Var.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        addView(frameLayout, b1f.t(28, 28, 16, 14, 0, 0, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(i2);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (b == 0) {
            textView.setTypeface(am.o());
        }
        addView(textView, b1f.q(-2, -2, 0.0f, 16, 10, 0, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 10.0f);
        textView2.setTextColor(-14509328);
        textView2.setGravity(17);
        textView2.setPadding(am.M(5.0f), 0, am.M(5.0f), 0);
        textView2.setBackground(jwb.b0(am.M(7.0f), jwb.r1(0.1f, -14509328)));
        addView(textView2, b1f.q(-2, 15, 0.0f, 16, 6, 0, 0, 0));
        addView(new View(context), b1f.l(1.0f, 0, 1));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTypeface(am.o());
        textView3.setTextColor(i2);
        textView3.setSingleLine();
        Drawable mutate = context.getResources().getDrawable(2131231963).mutate();
        mutate.setBounds(0, 0, am.M(13.0f), am.M(13.0f));
        textView3.setCompoundDrawables(mutate, null, null, null);
        textView3.setCompoundDrawablePadding(am.M(3.0f));
        addView(textView3, b1f.q(-2, -2, 0.0f, 16, 8, 0, 20, 0));
    }
}
