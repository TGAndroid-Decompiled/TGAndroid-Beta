package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
public final class ulc extends FrameLayout implements h0c {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final tlc d;
    public final tlc e;
    public int f;
    public int h;

    public ulc(Activity activity) {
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
        textView.setText(wi6.M0(2131743368, null));
        linearLayout.addView(textView, n6f.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(bm.O(2.0f), 1.0f);
        linearLayout.addView(textView2, n6f.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), n6f.p(-2, 1, 17.0f, 1));
        tlc tlcVar = new tlc(activity);
        this.d = tlcVar;
        tlcVar.setPadding(bm.M(10.0f), bm.M(5.0f), bm.M(10.0f), bm.M(7.0f));
        tlcVar.setTypeface(bm.o());
        tlcVar.setTextSize(1, 14.22f);
        tlcVar.setText(wi6.M0(2131743387, null));
        linearLayout2.addView(tlcVar, n6f.o(-2, 30));
        linearLayout2.addView(new Space(activity), n6f.p(-2, 1, 17.0f, 1));
        tlc tlcVar2 = new tlc(activity);
        this.e = tlcVar2;
        tlcVar2.setPadding(bm.M(10.0f), bm.M(5.0f), bm.M(10.0f), bm.M(7.0f));
        tlcVar2.setTypeface(bm.o());
        tlcVar2.setTextSize(1, 14.22f);
        tlcVar2.setText(wi6.M0(2131743377, null));
        linearLayout2.addView(tlcVar2, n6f.o(-2, 30));
        linearLayout2.addView(new Space(activity), n6f.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, n6f.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, n6f.e(-1, -1, 119));
        updateColors();
    }

    public static String a(qlc qlcVar) {
        if (qlcVar == null) {
            return "";
        }
        String str = qlcVar.f;
        String valueOf = String.valueOf(qlcVar.e);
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
        tlc tlcVar;
        tlc tlcVar2;
        float f;
        TextView textView2 = this.b;
        if (textView2 != null && (textView = this.c) != null && (tlcVar = this.d) != null && (tlcVar2 = this.e) != null) {
            textView2.setTextColor(p0c.v0(null, p0c.A6, false));
            textView.setTextColor(p0c.v0(null, p0c.s6, false));
            int i = p0c.C6;
            tlcVar.setTextColor(p0c.v0(null, i, false));
            int v0 = p0c.v0(null, i, false);
            float f2 = 0.15f;
            if (p0c.I.o()) {
                f = 0.3f;
            } else {
                f = 0.15f;
            }
            int p1 = p0c.p1(f, v0);
            if (tlcVar.getBackground() != null) {
                if (p1 != this.f) {
                    p0c.F1(tlcVar.getBackground(), p1, true);
                }
            } else {
                tlcVar.setBackground(p0c.d0(p1, 7, bm.M(8.0f)));
            }
            int i2 = p0c.k7;
            tlcVar2.setTextColor(p0c.v0(null, i2, false));
            int v02 = p0c.v0(null, i2, false);
            if (p0c.I.o()) {
                f2 = 0.3f;
            }
            int p12 = p0c.p1(f2, v02);
            if (tlcVar2.getBackground() != null) {
                if (p12 != this.h) {
                    p0c.F1(tlcVar2.getBackground(), p12, true);
                }
            } else {
                tlcVar2.setBackground(p0c.d0(p12, 7, bm.M(8.0f)));
            }
            this.f = p1;
            this.h = p12;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
