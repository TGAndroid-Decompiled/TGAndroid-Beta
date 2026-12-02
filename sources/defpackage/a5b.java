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
public final class a5b extends LinearLayout {
    public static HashMap F;
    public boolean E;
    public final int a;
    public final oc0 b;
    public final af0 c;
    public final af0 d;
    public int e;
    public final TextView f;
    public final LinearLayout.LayoutParams h;
    public final na6 n;
    public final TextView r;
    public final TextView s;
    public final SpannableString w;
    public final SpannableString x;
    public boolean y;

    public a5b(int i, stb stbVar, Context context) {
        super(context);
        this.e = 1;
        this.a = i;
        setOrientation(0);
        a91 a91Var = new a91(this, context, stbVar);
        addView(a91Var, tye.p(72, -1, 0.0f, 115));
        af0 af0Var = new af0(context);
        this.d = af0Var;
        af0Var.setRoundRadius(ol.M(46.0f));
        a91Var.addView(af0Var, tye.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.b = new oc0((stb) null);
        af0 af0Var2 = new af0(context);
        this.c = af0Var2;
        af0Var2.setRoundRadius(ol.M(46.0f));
        a91Var.addView(af0Var2, tye.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(19);
        addView(linearLayout, tye.p(-2, -1, 1.0f, 119));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTypeface(ol.o());
        int i2 = xtb.G6;
        vub.X(textView, i2, stbVar);
        textView.setTextSize(1, 16.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams k = tye.k(0.0f, 0.0f, 0.0f, 4.33f, -1, -2);
        this.h = k;
        linearLayout.addView(textView, k);
        na6 na6Var = new na6(context, null);
        this.n = na6Var;
        vub.X(na6Var, i2, stbVar);
        na6Var.setTextSize(1, 13.0f);
        na6Var.setEllipsize(truncateAt);
        na6Var.setSingleLine(true);
        linearLayout.addView(na6Var, tye.k(0.0f, 0.0f, 0.0f, 0.33f, -1, -2));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        vub.X(textView2, xtb.z6, stbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2, tye.o(-1, -2));
        TextView textView3 = new TextView(context);
        this.s = textView3;
        textView3.setTypeface(ol.o());
        textView3.setTextSize(1, 15.3f);
        textView3.setGravity(5);
        addView(textView3, tye.q(-2, -2, 0.0f, 21, 8, 0, 20, 0));
        SpannableString spannableString = new SpannableString("⭐️");
        this.w = spannableString;
        Drawable e = z00.e(context, 2131232779);
        e.setBounds(0, 0, ol.M(21.0f), ol.M(21.0f));
        spannableString.setSpan(new ImageSpan(e), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("TON");
        this.x = spannableString2;
        mo2 mo2Var = new mo2(0, z00.e(context, 2131231964));
        mo2Var.d = false;
        mo2Var.c(ol.M(18.0f));
        mo2Var.s = ol.M(0.5f);
        spannableString2.setSpan(mo2Var, 0, spannableString2.length(), 33);
    }

    public static po2 a(int i, String str) {
        if (i != 44) {
            return tea.a(i, str);
        }
        HashMap hashMap = F;
        if (hashMap == null) {
            hashMap = new HashMap();
            F = hashMap;
        }
        po2 po2Var = (po2) hashMap.get(str);
        if (po2Var == null) {
            HashMap hashMap2 = F;
            po2 a = tea.a(44, str);
            hashMap2.put(str, a);
            return a;
        }
        return po2Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.E) {
            if (pf6.a0) {
                M = 0.0f;
            } else {
                M = ol.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (pf6.a0) {
                i = ol.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f, measuredHeight, measuredWidth - i, getMeasuredHeight(), xtb.j0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ol.M(f), 1073741824));
    }
}
