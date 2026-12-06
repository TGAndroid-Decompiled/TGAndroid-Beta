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
public final class v6b extends LinearLayout {
    public static HashMap F;
    public boolean E;
    public final int a;
    public final uc0 b;
    public final gf0 c;
    public final gf0 d;
    public int e;
    public final TextView f;
    public final LinearLayout.LayoutParams h;
    public final db6 n;
    public final TextView r;
    public final TextView s;
    public final SpannableString w;
    public final SpannableString x;
    public boolean y;

    public v6b(int i, nvb nvbVar, Context context) {
        super(context);
        this.e = 1;
        this.a = i;
        setOrientation(0);
        g91 g91Var = new g91(this, context, nvbVar);
        addView(g91Var, n0f.p(72, -1, 0.0f, 115));
        gf0 gf0Var = new gf0(context);
        this.d = gf0Var;
        gf0Var.setRoundRadius(ul.M(46.0f));
        g91Var.addView(gf0Var, n0f.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.b = new uc0((nvb) null);
        gf0 gf0Var2 = new gf0(context);
        this.c = gf0Var2;
        gf0Var2.setRoundRadius(ul.M(46.0f));
        g91Var.addView(gf0Var2, n0f.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(19);
        addView(linearLayout, n0f.p(-2, -1, 1.0f, 119));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTypeface(ul.o());
        int i2 = svb.G6;
        qwb.X(textView, i2, nvbVar);
        textView.setTextSize(1, 16.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams k = n0f.k(0.0f, 0.0f, 0.0f, 4.33f, -1, -2);
        this.h = k;
        linearLayout.addView(textView, k);
        db6 db6Var = new db6(context, null);
        this.n = db6Var;
        qwb.X(db6Var, i2, nvbVar);
        db6Var.setTextSize(1, 13.0f);
        db6Var.setEllipsize(truncateAt);
        db6Var.setSingleLine(true);
        linearLayout.addView(db6Var, n0f.k(0.0f, 0.0f, 0.0f, 0.33f, -1, -2));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        qwb.X(textView2, svb.z6, nvbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2, n0f.o(-1, -2));
        TextView textView3 = new TextView(context);
        this.s = textView3;
        textView3.setTypeface(ul.o());
        textView3.setTextSize(1, 15.3f);
        textView3.setGravity(5);
        addView(textView3, n0f.q(-2, -2, 0.0f, 21, 8, 0, 20, 0));
        SpannableString spannableString = new SpannableString("⭐️");
        this.w = spannableString;
        Drawable e = f10.e(context, 2131232783);
        e.setBounds(0, 0, ul.M(21.0f), ul.M(21.0f));
        spannableString.setSpan(new ImageSpan(e), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("TON");
        this.x = spannableString2;
        ro2 ro2Var = new ro2(0, f10.e(context, 2131231964));
        ro2Var.d = false;
        ro2Var.c(ul.M(18.0f));
        ro2Var.s = ul.M(0.5f);
        spannableString2.setSpan(ro2Var, 0, spannableString2.length(), 33);
    }

    public static uo2 a(int i, String str) {
        if (i != 44) {
            return lga.a(i, str);
        }
        HashMap hashMap = F;
        if (hashMap == null) {
            hashMap = new HashMap();
            F = hashMap;
        }
        uo2 uo2Var = (uo2) hashMap.get(str);
        if (uo2Var == null) {
            HashMap hashMap2 = F;
            uo2 a = lga.a(44, str);
            hashMap2.put(str, a);
            return a;
        }
        return uo2Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.E) {
            if (fg6.a0) {
                M = 0.0f;
            } else {
                M = ul.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fg6.a0) {
                i = ul.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f, measuredHeight, measuredWidth - i, getMeasuredHeight(), svb.j0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ul.M(f), 1073741824));
    }
}
