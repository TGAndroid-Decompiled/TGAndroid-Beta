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
public final class lz4 extends LinearLayout {
    public final gz4 a;
    public final wf0 b;
    public final bd c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final nz4 h;

    public lz4(nz4 nz4Var, Context context) {
        super(context);
        int i;
        this.h = nz4Var;
        setOrientation(0);
        setGravity(16);
        setOutlineProvider(null);
        int i2 = nz4.U1;
        wue wueVar = nz4Var.K0;
        int i3 = nz4Var.x1;
        gz4 gz4Var = new gz4(context, wueVar);
        this.a = gz4Var;
        addView(gz4Var, g2i.t(18, 18, 16, 20, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        wf0 wf0Var = new wf0(context);
        this.b = wf0Var;
        byte b = nz4Var.k1;
        if (b == 3) {
            i = 24;
        } else {
            i = 28;
        }
        frameLayout.addView(wf0Var, g2i.e(i, i, 17));
        bd bdVar = new bd(context, (byte) 5);
        this.c = bdVar;
        frameLayout.addView(bdVar, g2i.e(24, 24, 17));
        if (b == 3) {
            wf0Var.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
        }
        addView(frameLayout, g2i.t(28, 28, 16, 14, 0, 0, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(i3);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (b == 0) {
            textView.setTypeface(pm.o());
        }
        addView(textView, g2i.q(-2, -2, 0.0f, 16, 10, 0, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 10.0f);
        textView2.setTextColor(-14509328);
        textView2.setGravity(17);
        textView2.setPadding(pm.M(5.0f), 0, pm.M(5.0f), 0);
        textView2.setBackground(ave.Z(pm.M(7.0f), ave.q1(0.1f, -14509328)));
        addView(textView2, g2i.q(-2, 15, 0.0f, 16, 6, 0, 0, 0));
        addView(new View(context), g2i.l(1.0f, 0, 1));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTypeface(pm.o());
        textView3.setTextColor(i3);
        textView3.setSingleLine();
        Drawable mutate = context.getResources().getDrawable(2131231968).mutate();
        mutate.setBounds(0, 0, pm.M(13.0f), pm.M(13.0f));
        textView3.setCompoundDrawables(mutate, null, null, null);
        textView3.setCompoundDrawablePadding(pm.M(3.0f));
        addView(textView3, g2i.q(-2, -2, 0.0f, 16, 8, 0, 20, 0));
    }
}
