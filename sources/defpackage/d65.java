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
public final class d65 extends LinearLayout {
    public final y55 a;
    public final yg0 b;
    public final f65 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final g65 h;

    public d65(g65 g65Var, Context context) {
        super(context);
        int i;
        this.h = g65Var;
        setOrientation(0);
        setGravity(16);
        setOutlineProvider(null);
        Object obj = g65.W1;
        z6c z6cVar = g65Var.K0;
        int i2 = g65Var.z1;
        y55 y55Var = new y55(context, z6cVar);
        this.a = y55Var;
        addView(y55Var, eff.t(18, 18, 16, 20, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        byte b = g65Var.k1;
        if (b == 3) {
            i = 24;
        } else {
            i = 28;
        }
        frameLayout.addView(yg0Var, eff.e(i, i, 17));
        f65 f65Var = new f65(context);
        this.c = f65Var;
        frameLayout.addView(f65Var, eff.e(24, 24, 17));
        if (b == 3) {
            yg0Var.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        addView(frameLayout, eff.t(28, 28, 16, 14, 0, 0, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(i2);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (b == 0) {
            textView.setTypeface(cn.o());
        }
        addView(textView, eff.q(-2, -2, 0.0f, 16, 10, 0, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 10.0f);
        textView2.setTextColor(-14509328);
        textView2.setGravity(17);
        textView2.setPadding(cn.M(5.0f), 0, cn.M(5.0f), 0);
        textView2.setBackground(d7c.Z(cn.M(7.0f), d7c.q1(0.1f, -14509328)));
        addView(textView2, eff.q(-2, 15, 0.0f, 16, 6, 0, 0, 0));
        addView(new View(context), eff.l(1.0f, 0, 1));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTypeface(cn.o());
        textView3.setTextColor(i2);
        textView3.setSingleLine();
        Drawable mutate = context.getResources().getDrawable(2131231968).mutate();
        mutate.setBounds(0, 0, cn.M(13.0f), cn.M(13.0f));
        textView3.setCompoundDrawables(mutate, null, null, null);
        textView3.setCompoundDrawablePadding(cn.M(3.0f));
        addView(textView3, eff.q(-2, -2, 0.0f, 16, 8, 0, 20, 0));
    }
}
