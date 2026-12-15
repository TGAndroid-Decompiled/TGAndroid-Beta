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
public final class v05 extends LinearLayout {
    public final q05 a;
    public final mf0 b;
    public final x05 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final y05 h;

    public v05(y05 y05Var, Context context) {
        super(context);
        int i;
        this.h = y05Var;
        setOrientation(0);
        setGravity(16);
        setOutlineProvider(null);
        Object obj = y05.N1;
        yxb yxbVar = y05Var.H0;
        int i2 = y05Var.x1;
        q05 q05Var = new q05(context, yxbVar);
        this.a = q05Var;
        addView(q05Var, h3f.t(18, 18, 16, 20, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        byte b = y05Var.h1;
        if (b == 3) {
            i = 24;
        } else {
            i = 28;
        }
        frameLayout.addView(mf0Var, h3f.e(i, i, 17));
        x05 x05Var = new x05(context);
        this.c = x05Var;
        frameLayout.addView(x05Var, h3f.e(24, 24, 17));
        if (b == 3) {
            mf0Var.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        addView(frameLayout, h3f.t(28, 28, 16, 14, 0, 0, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(i2);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (b == 0) {
            textView.setTypeface(bm.o());
        }
        addView(textView, h3f.q(-2, -2, 0.0f, 16, 10, 0, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 10.0f);
        textView2.setTextColor(-14509328);
        textView2.setGravity(17);
        textView2.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        textView2.setBackground(cyb.Y(bm.M(7.0f), cyb.p1(0.1f, -14509328)));
        addView(textView2, h3f.q(-2, 15, 0.0f, 16, 6, 0, 0, 0));
        addView(new View(context), h3f.l(1.0f, 0, 1));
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
        addView(textView3, h3f.q(-2, -2, 0.0f, 16, 8, 0, 20, 0));
    }
}
