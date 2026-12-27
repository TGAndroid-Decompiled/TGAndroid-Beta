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
public final class a65 extends LinearLayout {
    public final v55 a;
    public final vg0 b;
    public final c65 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final d65 h;

    public a65(d65 d65Var, Context context) {
        super(context);
        int i;
        this.h = d65Var;
        setOrientation(0);
        setGravity(16);
        setOutlineProvider(null);
        int i2 = d65.U1;
        krd krdVar = d65Var.K0;
        int i3 = d65Var.x1;
        v55 v55Var = new v55(context, krdVar);
        this.a = v55Var;
        addView(v55Var, tzg.t(18, 18, 16, 20, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        byte b = d65Var.k1;
        if (b == 3) {
            i = 24;
        } else {
            i = 28;
        }
        frameLayout.addView(vg0Var, tzg.e(i, i, 17));
        c65 c65Var = new c65(context);
        this.c = c65Var;
        frameLayout.addView(c65Var, tzg.e(24, 24, 17));
        if (b == 3) {
            vg0Var.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
        }
        addView(frameLayout, tzg.t(28, 28, 16, 14, 0, 0, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(i3);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (b == 0) {
            textView.setTypeface(an.o());
        }
        addView(textView, tzg.q(-2, -2, 0.0f, 16, 10, 0, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 10.0f);
        textView2.setTextColor(-14509328);
        textView2.setGravity(17);
        textView2.setPadding(an.M(5.0f), 0, an.M(5.0f), 0);
        textView2.setBackground(ord.Z(an.M(7.0f), ord.q1(0.1f, -14509328)));
        addView(textView2, tzg.q(-2, 15, 0.0f, 16, 6, 0, 0, 0));
        addView(new View(context), tzg.l(1.0f, 0, 1));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTypeface(an.o());
        textView3.setTextColor(i3);
        textView3.setSingleLine();
        Drawable mutate = context.getResources().getDrawable(2131231968).mutate();
        mutate.setBounds(0, 0, an.M(13.0f), an.M(13.0f));
        textView3.setCompoundDrawables(mutate, null, null, null);
        textView3.setCompoundDrawablePadding(an.M(3.0f));
        addView(textView3, tzg.q(-2, -2, 0.0f, 16, 8, 0, 20, 0));
    }
}
