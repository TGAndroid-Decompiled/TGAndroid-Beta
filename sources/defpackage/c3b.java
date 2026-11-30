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
public final class c3b extends LinearLayout {
    public static HashMap F;
    public boolean E;
    public final int a;
    public final rb0 b;
    public final de0 c;
    public final de0 d;
    public int e;
    public final TextView f;
    public final LinearLayout.LayoutParams h;
    public final v86 n;
    public final TextView r;
    public final TextView s;
    public final SpannableString w;
    public final SpannableString x;
    public boolean y;

    public c3b(int i, trb trbVar, Context context) {
        super(context);
        this.e = 1;
        this.a = i;
        setOrientation(0);
        c81 c81Var = new c81(this, context, trbVar);
        addView(c81Var, rwe.p(72, -1, 0.0f, 115));
        de0 de0Var = new de0(context);
        this.d = de0Var;
        de0Var.setRoundRadius(hl.M(46.0f));
        c81Var.addView(de0Var, rwe.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.b = new rb0((trb) null);
        de0 de0Var2 = new de0(context);
        this.c = de0Var2;
        de0Var2.setRoundRadius(hl.M(46.0f));
        c81Var.addView(de0Var2, rwe.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(19);
        addView(linearLayout, rwe.p(-2, -1, 1.0f, 119));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTypeface(hl.o());
        int i2 = xrb.G6;
        vsb.X(textView, i2, trbVar);
        textView.setTextSize(1, 16.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams k = rwe.k(0.0f, 0.0f, 0.0f, 4.33f, -1, -2);
        this.h = k;
        linearLayout.addView(textView, k);
        v86 v86Var = new v86(context, null);
        this.n = v86Var;
        vsb.X(v86Var, i2, trbVar);
        v86Var.setTextSize(1, 13.0f);
        v86Var.setEllipsize(truncateAt);
        v86Var.setSingleLine(true);
        linearLayout.addView(v86Var, rwe.k(0.0f, 0.0f, 0.0f, 0.33f, -1, -2));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        vsb.X(textView2, xrb.z6, trbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2, rwe.o(-1, -2));
        TextView textView3 = new TextView(context);
        this.s = textView3;
        textView3.setTypeface(hl.o());
        textView3.setTextSize(1, 15.3f);
        textView3.setGravity(5);
        addView(textView3, rwe.q(-2, -2, 0.0f, 21, 8, 0, 20, 0));
        SpannableString spannableString = new SpannableString("⭐️");
        this.w = spannableString;
        Drawable e = b00.e(context, 2131232778);
        e.setBounds(0, 0, hl.M(21.0f), hl.M(21.0f));
        spannableString.setSpan(new ImageSpan(e), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("TON");
        this.x = spannableString2;
        gn2 gn2Var = new gn2(0, b00.e(context, 2131231964));
        gn2Var.d = false;
        gn2Var.c(hl.M(18.0f));
        gn2Var.s = hl.M(0.5f);
        spannableString2.setSpan(gn2Var, 0, spannableString2.length(), 33);
    }

    public static jn2 a(int i, String str) {
        if (i != 44) {
            return zca.a(i, str);
        }
        HashMap hashMap = F;
        if (hashMap == null) {
            hashMap = new HashMap();
            F = hashMap;
        }
        jn2 jn2Var = (jn2) hashMap.get(str);
        if (jn2Var == null) {
            HashMap hashMap2 = F;
            jn2 a = zca.a(44, str);
            hashMap2.put(str, a);
            return a;
        }
        return jn2Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.E) {
            if (xd6.a0) {
                M = 0.0f;
            } else {
                M = hl.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xd6.a0) {
                i = hl.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f, measuredHeight, measuredWidth - i, getMeasuredHeight(), xrb.j0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(hl.M(f), 1073741824));
    }
}
