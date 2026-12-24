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
public final class g65 extends LinearLayout {
    public final b65 a;
    public final yg0 b;
    public final i65 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final j65 h;

    public g65(j65 j65Var, Context context) {
        super(context);
        int i;
        this.h = j65Var;
        setOrientation(0);
        setGravity(16);
        setOutlineProvider(null);
        Object obj = j65.Q1;
        h8c h8cVar = j65Var.K0;
        int i2 = j65Var.A1;
        b65 b65Var = new b65(context, h8cVar);
        this.a = b65Var;
        addView(b65Var, mgf.t(18, 18, 16, 20, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        byte b = j65Var.k1;
        if (b == 3) {
            i = 24;
        } else {
            i = 28;
        }
        frameLayout.addView(yg0Var, mgf.e(i, i, 17));
        i65 i65Var = new i65(context);
        this.c = i65Var;
        frameLayout.addView(i65Var, mgf.e(24, 24, 17));
        if (b == 3) {
            yg0Var.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        addView(frameLayout, mgf.t(28, 28, 16, 14, 0, 0, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(i2);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (b == 0) {
            textView.setTypeface(cn.o());
        }
        addView(textView, mgf.q(-2, -2, 0.0f, 16, 10, 0, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 10.0f);
        textView2.setTextColor(-14509328);
        textView2.setGravity(17);
        textView2.setPadding(cn.M(5.0f), 0, cn.M(5.0f), 0);
        textView2.setBackground(l8c.Z(cn.M(7.0f), l8c.q1(0.1f, -14509328)));
        addView(textView2, mgf.q(-2, 15, 0.0f, 16, 6, 0, 0, 0));
        addView(new View(context), mgf.l(1.0f, 0, 1));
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
        addView(textView3, mgf.q(-2, -2, 0.0f, 16, 8, 0, 20, 0));
    }
}
