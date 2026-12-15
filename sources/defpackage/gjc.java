package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
public final class gjc extends FrameLayout implements zxb {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final fjc d;
    public final fjc e;
    public int f;
    public int h;

    public gjc(Activity activity) {
        super(activity);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setText(ki6.M0(2131743449, null));
        linearLayout.addView(textView, l3f.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(bm.O(2.0f), 1.0f);
        linearLayout.addView(textView2, l3f.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), l3f.p(-2, 1, 17.0f, 1));
        fjc fjcVar = new fjc(activity);
        this.d = fjcVar;
        fjcVar.setPadding(bm.M(10.0f), bm.M(5.0f), bm.M(10.0f), bm.M(7.0f));
        fjcVar.setTypeface(bm.o());
        fjcVar.setTextSize(1, 14.22f);
        fjcVar.setText(ki6.M0(2131743468, null));
        linearLayout2.addView(fjcVar, l3f.o(-2, 30));
        linearLayout2.addView(new Space(activity), l3f.p(-2, 1, 17.0f, 1));
        fjc fjcVar2 = new fjc(activity);
        this.e = fjcVar2;
        fjcVar2.setPadding(bm.M(10.0f), bm.M(5.0f), bm.M(10.0f), bm.M(7.0f));
        fjcVar2.setTypeface(bm.o());
        fjcVar2.setTextSize(1, 14.22f);
        fjcVar2.setText(ki6.M0(2131743458, null));
        linearLayout2.addView(fjcVar2, l3f.o(-2, 30));
        linearLayout2.addView(new Space(activity), l3f.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, l3f.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, l3f.e(-1, -1, 119));
        updateColors();
    }

    public static String a(cjc cjcVar) {
        if (cjcVar == null) {
            return "";
        }
        String str = cjcVar.f;
        String valueOf = String.valueOf(cjcVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return o40.j(valueOf, str);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = bm.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(bm.q.y, Integer.MIN_VALUE);
        LinearLayout linearLayout = this.a;
        linearLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight() + 1, 1073741824));
    }

    @Override
    public final void updateColors() {
        TextView textView;
        fjc fjcVar;
        fjc fjcVar2;
        float f;
        TextView textView2 = this.b;
        if (textView2 != null && (textView = this.c) != null && (fjcVar = this.d) != null && (fjcVar2 = this.e) != null) {
            textView2.setTextColor(gyb.v0(null, gyb.A6, false));
            textView.setTextColor(gyb.v0(null, gyb.s6, false));
            int i = gyb.C6;
            fjcVar.setTextColor(gyb.v0(null, i, false));
            int v0 = gyb.v0(null, i, false);
            float f2 = 0.15f;
            if (gyb.I.o()) {
                f = 0.3f;
            } else {
                f = 0.15f;
            }
            int p1 = gyb.p1(f, v0);
            if (fjcVar.getBackground() != null) {
                if (p1 != this.f) {
                    gyb.F1(fjcVar.getBackground(), p1, true);
                }
            } else {
                fjcVar.setBackground(gyb.c0(p1, 7, bm.M(8.0f)));
            }
            int i2 = gyb.k7;
            fjcVar2.setTextColor(gyb.v0(null, i2, false));
            int v02 = gyb.v0(null, i2, false);
            if (gyb.I.o()) {
                f2 = 0.3f;
            }
            int p12 = gyb.p1(f2, v02);
            if (fjcVar2.getBackground() != null) {
                if (p12 != this.h) {
                    gyb.F1(fjcVar2.getBackground(), p12, true);
                }
            } else {
                fjcVar2.setBackground(gyb.c0(p12, 7, bm.M(8.0f)));
            }
            this.f = p1;
            this.h = p12;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
