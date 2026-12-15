package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
public final class cjc extends FrameLayout implements vxb {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final bjc d;
    public final bjc e;
    public int f;
    public int h;

    public cjc(Activity activity) {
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
        textView.setText(hi6.M0(2131743449, null));
        linearLayout.addView(textView, h3f.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(bm.O(2.0f), 1.0f);
        linearLayout.addView(textView2, h3f.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), h3f.p(-2, 1, 17.0f, 1));
        bjc bjcVar = new bjc(activity);
        this.d = bjcVar;
        bjcVar.setPadding(bm.M(10.0f), bm.M(5.0f), bm.M(10.0f), bm.M(7.0f));
        bjcVar.setTypeface(bm.o());
        bjcVar.setTextSize(1, 14.22f);
        bjcVar.setText(hi6.M0(2131743468, null));
        linearLayout2.addView(bjcVar, h3f.o(-2, 30));
        linearLayout2.addView(new Space(activity), h3f.p(-2, 1, 17.0f, 1));
        bjc bjcVar2 = new bjc(activity);
        this.e = bjcVar2;
        bjcVar2.setPadding(bm.M(10.0f), bm.M(5.0f), bm.M(10.0f), bm.M(7.0f));
        bjcVar2.setTypeface(bm.o());
        bjcVar2.setTextSize(1, 14.22f);
        bjcVar2.setText(hi6.M0(2131743458, null));
        linearLayout2.addView(bjcVar2, h3f.o(-2, 30));
        linearLayout2.addView(new Space(activity), h3f.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, h3f.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, h3f.e(-1, -1, 119));
        updateColors();
    }

    public static String a(yic yicVar) {
        if (yicVar == null) {
            return "";
        }
        String str = yicVar.f;
        String valueOf = String.valueOf(yicVar.e);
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
        bjc bjcVar;
        bjc bjcVar2;
        float f;
        TextView textView2 = this.b;
        if (textView2 != null && (textView = this.c) != null && (bjcVar = this.d) != null && (bjcVar2 = this.e) != null) {
            textView2.setTextColor(cyb.v0(null, cyb.A6, false));
            textView.setTextColor(cyb.v0(null, cyb.s6, false));
            int i = cyb.C6;
            bjcVar.setTextColor(cyb.v0(null, i, false));
            int v0 = cyb.v0(null, i, false);
            float f2 = 0.15f;
            if (cyb.I.o()) {
                f = 0.3f;
            } else {
                f = 0.15f;
            }
            int p1 = cyb.p1(f, v0);
            if (bjcVar.getBackground() != null) {
                if (p1 != this.f) {
                    cyb.F1(bjcVar.getBackground(), p1, true);
                }
            } else {
                bjcVar.setBackground(cyb.c0(p1, 7, bm.M(8.0f)));
            }
            int i2 = cyb.k7;
            bjcVar2.setTextColor(cyb.v0(null, i2, false));
            int v02 = cyb.v0(null, i2, false);
            if (cyb.I.o()) {
                f2 = 0.3f;
            }
            int p12 = cyb.p1(f2, v02);
            if (bjcVar2.getBackground() != null) {
                if (p12 != this.h) {
                    cyb.F1(bjcVar2.getBackground(), p12, true);
                }
            } else {
                bjcVar2.setBackground(cyb.c0(p12, 7, bm.M(8.0f)));
            }
            this.f = p1;
            this.h = p12;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
