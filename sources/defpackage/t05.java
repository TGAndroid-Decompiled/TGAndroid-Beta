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
public final class t05 extends LinearLayout {
    public final o05 a;
    public final mf0 b;
    public final v05 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final w05 h;

    public t05(w05 w05Var, Context context) {
        super(context);
        int i;
        this.h = w05Var;
        setOrientation(0);
        setGravity(16);
        setOutlineProvider(null);
        Object obj = w05.N1;
        rxb rxbVar = w05Var.H0;
        int i2 = w05Var.x1;
        o05 o05Var = new o05(context, rxbVar);
        this.a = o05Var;
        addView(o05Var, x2f.t(18, 18, 16, 20, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        byte b = w05Var.h1;
        if (b == 3) {
            i = 24;
        } else {
            i = 28;
        }
        frameLayout.addView(mf0Var, x2f.e(i, i, 17));
        v05 v05Var = new v05(context);
        this.c = v05Var;
        frameLayout.addView(v05Var, x2f.e(24, 24, 17));
        if (b == 3) {
            mf0Var.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        addView(frameLayout, x2f.t(28, 28, 16, 14, 0, 0, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(i2);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (b == 0) {
            textView.setTypeface(bm.o());
        }
        addView(textView, x2f.q(-2, -2, 0.0f, 16, 10, 0, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 10.0f);
        textView2.setTextColor(-14509328);
        textView2.setGravity(17);
        textView2.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        textView2.setBackground(vxb.Y(bm.M(7.0f), vxb.p1(0.1f, -14509328)));
        addView(textView2, x2f.q(-2, 15, 0.0f, 16, 6, 0, 0, 0));
        addView(new View(context), x2f.l(1.0f, 0, 1));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTypeface(bm.o());
        textView3.setTextColor(i2);
        textView3.setSingleLine();
        Drawable mutate = context.getResources().getDrawable(2131231963).mutate();
        mutate.setBounds(0, 0, bm.M(13.0f), bm.M(13.0f));
        textView3.setCompoundDrawables(mutate, null, null, null);
        textView3.setCompoundDrawablePadding(bm.M(3.0f));
        addView(textView3, x2f.q(-2, -2, 0.0f, 16, 8, 0, 20, 0));
    }
}
