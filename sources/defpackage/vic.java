package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
public final class vic extends FrameLayout implements oxb {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final uic d;
    public final uic e;
    public int f;
    public int h;

    public vic(Activity activity) {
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
        textView.setText(fi6.M0(2131743449, null));
        linearLayout.addView(textView, x2f.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(bm.O(2.0f), 1.0f);
        linearLayout.addView(textView2, x2f.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), x2f.p(-2, 1, 17.0f, 1));
        uic uicVar = new uic(activity);
        this.d = uicVar;
        uicVar.setPadding(bm.M(10.0f), bm.M(5.0f), bm.M(10.0f), bm.M(7.0f));
        uicVar.setTypeface(bm.o());
        uicVar.setTextSize(1, 14.22f);
        uicVar.setText(fi6.M0(2131743468, null));
        linearLayout2.addView(uicVar, x2f.o(-2, 30));
        linearLayout2.addView(new Space(activity), x2f.p(-2, 1, 17.0f, 1));
        uic uicVar2 = new uic(activity);
        this.e = uicVar2;
        uicVar2.setPadding(bm.M(10.0f), bm.M(5.0f), bm.M(10.0f), bm.M(7.0f));
        uicVar2.setTypeface(bm.o());
        uicVar2.setTextSize(1, 14.22f);
        uicVar2.setText(fi6.M0(2131743458, null));
        linearLayout2.addView(uicVar2, x2f.o(-2, 30));
        linearLayout2.addView(new Space(activity), x2f.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, x2f.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, x2f.e(-1, -1, 119));
        updateColors();
    }

    public static String a(ric ricVar) {
        if (ricVar == null) {
            return "";
        }
        String str = ricVar.f;
        String valueOf = String.valueOf(ricVar.e);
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
        uic uicVar;
        uic uicVar2;
        float f;
        TextView textView2 = this.b;
        if (textView2 != null && (textView = this.c) != null && (uicVar = this.d) != null && (uicVar2 = this.e) != null) {
            textView2.setTextColor(vxb.v0(null, vxb.A6, false));
            textView.setTextColor(vxb.v0(null, vxb.s6, false));
            int i = vxb.C6;
            uicVar.setTextColor(vxb.v0(null, i, false));
            int v0 = vxb.v0(null, i, false);
            float f2 = 0.15f;
            if (vxb.I.o()) {
                f = 0.3f;
            } else {
                f = 0.15f;
            }
            int p1 = vxb.p1(f, v0);
            if (uicVar.getBackground() != null) {
                if (p1 != this.f) {
                    vxb.F1(uicVar.getBackground(), p1, true);
                }
            } else {
                uicVar.setBackground(vxb.c0(p1, 7, bm.M(8.0f)));
            }
            int i2 = vxb.k7;
            uicVar2.setTextColor(vxb.v0(null, i2, false));
            int v02 = vxb.v0(null, i2, false);
            if (vxb.I.o()) {
                f2 = 0.3f;
            }
            int p12 = vxb.p1(f2, v02);
            if (uicVar2.getBackground() != null) {
                if (p12 != this.h) {
                    vxb.F1(uicVar2.getBackground(), p12, true);
                }
            } else {
                uicVar2.setBackground(vxb.c0(p12, 7, bm.M(8.0f)));
            }
            this.f = p1;
            this.h = p12;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
