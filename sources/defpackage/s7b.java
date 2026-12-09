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
public final class s7b extends LinearLayout {
    public static HashMap F;
    public boolean E;
    public final int a;
    public final zc0 b;
    public final lf0 c;
    public final lf0 d;
    public int e;
    public final TextView f;
    public final LinearLayout.LayoutParams h;
    public final ic6 n;
    public final TextView r;
    public final TextView s;
    public final SpannableString w;
    public final SpannableString x;
    public boolean y;

    public s7b(int i, iwb iwbVar, Context context) {
        super(context);
        this.e = 1;
        this.a = i;
        setOrientation(0);
        m91 m91Var = new m91(this, context, iwbVar);
        addView(m91Var, k1f.p(72, -1, 0.0f, 115));
        lf0 lf0Var = new lf0(context);
        this.d = lf0Var;
        lf0Var.setRoundRadius(bm.M(46.0f));
        m91Var.addView(lf0Var, k1f.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.b = new zc0((iwb) null);
        lf0 lf0Var2 = new lf0(context);
        this.c = lf0Var2;
        lf0Var2.setRoundRadius(bm.M(46.0f));
        m91Var.addView(lf0Var2, k1f.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(19);
        addView(linearLayout, k1f.p(-2, -1, 1.0f, 119));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTypeface(bm.o());
        int i2 = nwb.G6;
        lxb.X(textView, i2, iwbVar);
        textView.setTextSize(1, 16.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams k = k1f.k(0.0f, 0.0f, 0.0f, 4.33f, -1, -2);
        this.h = k;
        linearLayout.addView(textView, k);
        ic6 ic6Var = new ic6(context, null);
        this.n = ic6Var;
        lxb.X(ic6Var, i2, iwbVar);
        ic6Var.setTextSize(1, 13.0f);
        ic6Var.setEllipsize(truncateAt);
        ic6Var.setSingleLine(true);
        linearLayout.addView(ic6Var, k1f.k(0.0f, 0.0f, 0.0f, 0.33f, -1, -2));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        lxb.X(textView2, nwb.z6, iwbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2, k1f.o(-1, -2));
        TextView textView3 = new TextView(context);
        this.s = textView3;
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 15.3f);
        textView3.setGravity(5);
        addView(textView3, k1f.q(-2, -2, 0.0f, 21, 8, 0, 20, 0));
        SpannableString spannableString = new SpannableString("⭐️");
        this.w = spannableString;
        Drawable e = k10.e(context, 2131232786);
        e.setBounds(0, 0, bm.M(21.0f), bm.M(21.0f));
        spannableString.setSpan(new ImageSpan(e), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("TON");
        this.x = spannableString2;
        wo2 wo2Var = new wo2(0, k10.e(context, 2131231966));
        wo2Var.d = false;
        wo2Var.c(bm.M(18.0f));
        wo2Var.s = bm.M(0.5f);
        spannableString2.setSpan(wo2Var, 0, spannableString2.length(), 33);
    }

    public static zo2 a(int i, String str) {
        if (i != 44) {
            return gha.a(i, str);
        }
        HashMap hashMap = F;
        if (hashMap == null) {
            hashMap = new HashMap();
            F = hashMap;
        }
        zo2 zo2Var = (zo2) hashMap.get(str);
        if (zo2Var == null) {
            HashMap hashMap2 = F;
            zo2 a = gha.a(44, str);
            hashMap2.put(str, a);
            return a;
        }
        return zo2Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.E) {
            if (kh6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (kh6.a0) {
                i = bm.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f, measuredHeight, measuredWidth - i, getMeasuredHeight(), nwb.j0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(bm.M(f), 1073741824));
    }
}
