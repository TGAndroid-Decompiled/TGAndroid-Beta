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
public final class g4b extends LinearLayout {
    public static HashMap F;
    public boolean E;
    public final int a;
    public final bc0 b;
    public final ne0 c;
    public final ne0 d;
    public int e;
    public final TextView f;
    public final LinearLayout.LayoutParams h;
    public final t96 n;
    public final TextView r;
    public final TextView s;
    public final SpannableString w;
    public final SpannableString x;
    public boolean y;

    public g4b(int i, ysb ysbVar, Context context) {
        super(context);
        this.e = 1;
        this.a = i;
        setOrientation(0);
        o81 o81Var = new o81(this, context, ysbVar);
        addView(o81Var, uxe.p(72, -1, 0.0f, 115));
        ne0 ne0Var = new ne0(context);
        this.d = ne0Var;
        ne0Var.setRoundRadius(gl.M(46.0f));
        o81Var.addView(ne0Var, uxe.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.b = new bc0((ysb) null);
        ne0 ne0Var2 = new ne0(context);
        this.c = ne0Var2;
        ne0Var2.setRoundRadius(gl.M(46.0f));
        o81Var.addView(ne0Var2, uxe.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(19);
        addView(linearLayout, uxe.p(-2, -1, 1.0f, 119));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTypeface(gl.o());
        int i2 = ctb.G6;
        aub.X(textView, i2, ysbVar);
        textView.setTextSize(1, 16.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams k = uxe.k(0.0f, 0.0f, 0.0f, 4.33f, -1, -2);
        this.h = k;
        linearLayout.addView(textView, k);
        t96 t96Var = new t96(context, null);
        this.n = t96Var;
        aub.X(t96Var, i2, ysbVar);
        t96Var.setTextSize(1, 13.0f);
        t96Var.setEllipsize(truncateAt);
        t96Var.setSingleLine(true);
        linearLayout.addView(t96Var, uxe.k(0.0f, 0.0f, 0.0f, 0.33f, -1, -2));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        aub.X(textView2, ctb.z6, ysbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2, uxe.o(-1, -2));
        TextView textView3 = new TextView(context);
        this.s = textView3;
        textView3.setTypeface(gl.o());
        textView3.setTextSize(1, 15.3f);
        textView3.setGravity(5);
        addView(textView3, uxe.q(-2, -2, 0.0f, 21, 8, 0, 20, 0));
        SpannableString spannableString = new SpannableString("⭐️");
        this.w = spannableString;
        Drawable e = m00.e(context, 2131232778);
        e.setBounds(0, 0, gl.M(21.0f), gl.M(21.0f));
        spannableString.setSpan(new ImageSpan(e), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("TON");
        this.x = spannableString2;
        zn2 zn2Var = new zn2(0, m00.e(context, 2131231964));
        zn2Var.d = false;
        zn2Var.c(gl.M(18.0f));
        zn2Var.s = gl.M(0.5f);
        spannableString2.setSpan(zn2Var, 0, spannableString2.length(), 33);
    }

    public static co2 a(int i, String str) {
        if (i != 44) {
            return dea.a(i, str);
        }
        HashMap hashMap = F;
        if (hashMap == null) {
            hashMap = new HashMap();
            F = hashMap;
        }
        co2 co2Var = (co2) hashMap.get(str);
        if (co2Var == null) {
            HashMap hashMap2 = F;
            co2 a = dea.a(44, str);
            hashMap2.put(str, a);
            return a;
        }
        return co2Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.E) {
            if (ve6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ve6.a0) {
                i = gl.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f, measuredHeight, measuredWidth - i, getMeasuredHeight(), ctb.j0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(gl.M(f), 1073741824));
    }
}
