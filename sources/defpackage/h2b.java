package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashMap;
public final class h2b extends LinearLayout {
    public static HashMap I;
    public boolean H;
    public final int a;
    public final nd0 b;
    public final wf0 c;
    public final wf0 d;
    public int e;
    public final TextView f;
    public final LinearLayout.LayoutParams h;
    public final aa6 n;
    public final TextView r;
    public final TextView s;
    public final SpannableString w;
    public final SpannableString x;
    public boolean y;

    public h2b(int i, wue wueVar, Context context) {
        super(context);
        this.e = 1;
        this.a = i;
        setOrientation(0);
        b10 b10Var = new b10(this, context, wueVar);
        addView(b10Var, g2i.p(72, -1, 0.0f, 115));
        wf0 wf0Var = new wf0(context);
        this.d = wf0Var;
        wf0Var.setRoundRadius(pm.M(46.0f));
        b10Var.addView(wf0Var, g2i.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.b = new nd0((wue) null);
        wf0 wf0Var2 = new wf0(context);
        this.c = wf0Var2;
        wf0Var2.setRoundRadius(pm.M(46.0f));
        b10Var.addView(wf0Var2, g2i.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(19);
        addView(linearLayout, g2i.p(-2, -1, 1.0f, 119));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTypeface(pm.o());
        int i2 = ave.A6;
        bwe.X(textView, i2, wueVar);
        textView.setTextSize(1, 16.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams k = g2i.k(0.0f, 0.0f, 0.0f, 4.33f, -1, -2);
        this.h = k;
        linearLayout.addView(textView, k);
        aa6 aa6Var = new aa6(context, null);
        this.n = aa6Var;
        bwe.X(aa6Var, i2, wueVar);
        aa6Var.setTextSize(1, 13.0f);
        aa6Var.setEllipsize(truncateAt);
        aa6Var.setSingleLine(true);
        linearLayout.addView(aa6Var, g2i.k(0.0f, 0.0f, 0.0f, 0.33f, -1, -2));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        bwe.X(textView2, ave.t6, wueVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2, g2i.o(-1, -2));
        TextView textView3 = new TextView(context);
        this.s = textView3;
        textView3.setTypeface(pm.o());
        textView3.setTextSize(1, 15.3f);
        textView3.setGravity(5);
        addView(textView3, g2i.q(-2, -2, 0.0f, 21, 8, 0, 20, 0));
        SpannableString spannableString = new SpannableString("⭐️");
        this.w = spannableString;
        Drawable e = c50.e(context, 2131232791);
        e.setBounds(0, 0, pm.M(21.0f), pm.M(21.0f));
        spannableString.setSpan(new ImageSpan(e), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("TON");
        this.x = spannableString2;
        fn2 fn2Var = new fn2(0, c50.e(context, 2131231971));
        fn2Var.d = false;
        fn2Var.c(pm.M(18.0f));
        fn2Var.s = pm.M(0.5f);
        spannableString2.setSpan(fn2Var, 0, spannableString2.length(), 33);
    }

    public static in2 a(int i, String str) {
        if (i != 44) {
            return yca.b(i, str);
        }
        HashMap hashMap = I;
        if (hashMap == null) {
            hashMap = new HashMap();
            I = hashMap;
        }
        in2 in2Var = (in2) hashMap.get(str);
        if (in2Var == null) {
            HashMap hashMap2 = I;
            in2 b = yca.b(44, str);
            hashMap2.put(str, b);
            return b;
        }
        return in2Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.H) {
            if (rf6.a0) {
                M = 0.0f;
            } else {
                M = pm.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (rf6.a0) {
                i = pm.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f, measuredHeight, measuredWidth - i, getMeasuredHeight(), ave.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (this.y) {
            f = 71.0f;
        } else {
            f = 58.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(pm.M(f), 1073741824));
    }
}
