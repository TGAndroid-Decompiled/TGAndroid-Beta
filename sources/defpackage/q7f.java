package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
public final class q7f extends FrameLayout implements rle {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final p7f d;
    public final p7f e;
    public int f;
    public int h;

    public q7f(Activity activity) {
        super(activity);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        textView.setText(fj6.M0(2131743306, null));
        linearLayout.addView(textView, euh.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(nm.O(2.0f), 1.0f);
        linearLayout.addView(textView2, euh.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), euh.p(-2, 1, 17.0f, 1));
        p7f p7fVar = new p7f(activity);
        this.d = p7fVar;
        p7fVar.setPadding(nm.M(10.0f), nm.M(5.0f), nm.M(10.0f), nm.M(7.0f));
        p7fVar.setTypeface(nm.o());
        p7fVar.setTextSize(1, 14.22f);
        p7fVar.setText(fj6.M0(2131743325, null));
        linearLayout2.addView(p7fVar, euh.o(-2, 30));
        linearLayout2.addView(new Space(activity), euh.p(-2, 1, 17.0f, 1));
        p7f p7fVar2 = new p7f(activity);
        this.e = p7fVar2;
        p7fVar2.setPadding(nm.M(10.0f), nm.M(5.0f), nm.M(10.0f), nm.M(7.0f));
        p7fVar2.setTypeface(nm.o());
        p7fVar2.setTextSize(1, 14.22f);
        p7fVar2.setText(fj6.M0(2131743315, null));
        linearLayout2.addView(p7fVar2, euh.o(-2, 30));
        linearLayout2.addView(new Space(activity), euh.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, euh.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, euh.e(-1, -1, 119));
        updateColors();
    }

    public static String a(n7f n7fVar) {
        if (n7fVar == null) {
            return "";
        }
        String str = n7fVar.f;
        String valueOf = String.valueOf(n7fVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return h50.i(valueOf, str);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = nm.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(nm.q.y, Integer.MIN_VALUE);
        LinearLayout linearLayout = this.a;
        linearLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight() + 1, 1073741824));
    }

    @Override
    public final void updateColors() {
        TextView textView;
        p7f p7fVar;
        p7f p7fVar2;
        float f;
        TextView textView2 = this.b;
        if (textView2 != null && (textView = this.c) != null && (p7fVar = this.d) != null && (p7fVar2 = this.e) != null) {
            textView2.setTextColor(yle.v0(null, yle.A6, false));
            textView.setTextColor(yle.v0(null, yle.s6, false));
            int i = yle.C6;
            p7fVar.setTextColor(yle.v0(null, i, false));
            int v0 = yle.v0(null, i, false);
            float f2 = 0.15f;
            if (yle.I.o()) {
                f = 0.3f;
            } else {
                f = 0.15f;
            }
            int q1 = yle.q1(f, v0);
            if (p7fVar.getBackground() != null) {
                if (q1 != this.f) {
                    yle.G1(p7fVar.getBackground(), q1, true);
                }
            } else {
                p7fVar.setBackground(yle.d0(q1, 7, nm.M(8.0f)));
            }
            int i2 = yle.k7;
            p7fVar2.setTextColor(yle.v0(null, i2, false));
            int v02 = yle.v0(null, i2, false);
            if (yle.I.o()) {
                f2 = 0.3f;
            }
            int q12 = yle.q1(f2, v02);
            if (p7fVar2.getBackground() != null) {
                if (q12 != this.h) {
                    yle.G1(p7fVar2.getBackground(), q12, true);
                }
            } else {
                p7fVar2.setBackground(yle.d0(q12, 7, nm.M(8.0f)));
            }
            this.f = q1;
            this.h = q12;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
