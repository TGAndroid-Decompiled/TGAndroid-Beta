package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
public final class duc extends FrameLayout implements e8c {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final cuc d;
    public final cuc e;
    public int f;
    public int h;

    public duc(Activity activity) {
        super(activity);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        textView.setText(xo6.M0(2131743337, null));
        linearLayout.addView(textView, mgf.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(cn.O(2.0f), 1.0f);
        linearLayout.addView(textView2, mgf.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), mgf.p(-2, 1, 17.0f, 1));
        cuc cucVar = new cuc(activity);
        this.d = cucVar;
        cucVar.setPadding(cn.M(10.0f), cn.M(5.0f), cn.M(10.0f), cn.M(7.0f));
        cucVar.setTypeface(cn.o());
        cucVar.setTextSize(1, 14.22f);
        cucVar.setText(xo6.M0(2131743356, null));
        linearLayout2.addView(cucVar, mgf.o(-2, 30));
        linearLayout2.addView(new Space(activity), mgf.p(-2, 1, 17.0f, 1));
        cuc cucVar2 = new cuc(activity);
        this.e = cucVar2;
        cucVar2.setPadding(cn.M(10.0f), cn.M(5.0f), cn.M(10.0f), cn.M(7.0f));
        cucVar2.setTypeface(cn.o());
        cucVar2.setTextSize(1, 14.22f);
        cucVar2.setText(xo6.M0(2131743346, null));
        linearLayout2.addView(cucVar2, mgf.o(-2, 30));
        linearLayout2.addView(new Space(activity), mgf.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, mgf.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, mgf.e(-1, -1, 119));
        updateColors();
    }

    public static String a(ztc ztcVar) {
        if (ztcVar == null) {
            return "";
        }
        String str = ztcVar.f;
        String valueOf = String.valueOf(ztcVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return y50.i(valueOf, str);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = cn.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(cn.q.y, Integer.MIN_VALUE);
        LinearLayout linearLayout = this.a;
        linearLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight() + 1, 1073741824));
    }

    @Override
    public final void updateColors() {
        TextView textView;
        cuc cucVar;
        cuc cucVar2;
        float f;
        TextView textView2 = this.b;
        if (textView2 != null && (textView = this.c) != null && (cucVar = this.d) != null && (cucVar2 = this.e) != null) {
            textView2.setTextColor(l8c.v0(null, l8c.A6, false));
            textView.setTextColor(l8c.v0(null, l8c.s6, false));
            int i = l8c.C6;
            cucVar.setTextColor(l8c.v0(null, i, false));
            int v0 = l8c.v0(null, i, false);
            float f2 = 0.15f;
            if (l8c.I.o()) {
                f = 0.3f;
            } else {
                f = 0.15f;
            }
            int q1 = l8c.q1(f, v0);
            if (cucVar.getBackground() != null) {
                if (q1 != this.f) {
                    l8c.G1(cucVar.getBackground(), q1, true);
                }
            } else {
                cucVar.setBackground(l8c.d0(q1, 7, cn.M(8.0f)));
            }
            int i2 = l8c.k7;
            cucVar2.setTextColor(l8c.v0(null, i2, false));
            int v02 = l8c.v0(null, i2, false);
            if (l8c.I.o()) {
                f2 = 0.3f;
            }
            int q12 = l8c.q1(f2, v02);
            if (cucVar2.getBackground() != null) {
                if (q12 != this.h) {
                    l8c.G1(cucVar2.getBackground(), q12, true);
                }
            } else {
                cucVar2.setBackground(l8c.d0(q12, 7, cn.M(8.0f)));
            }
            this.f = q1;
            this.h = q12;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
