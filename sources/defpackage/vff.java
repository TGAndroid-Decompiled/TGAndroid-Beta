package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
public final class vff extends FrameLayout implements tue {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final uff d;
    public final uff e;
    public int f;
    public int h;

    public vff(Activity activity) {
        super(activity);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setText(rf6.M0(2131743304, null));
        linearLayout.addView(textView, g2i.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(pm.O(2.0f), 1.0f);
        linearLayout.addView(textView2, g2i.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), g2i.p(-2, 1, 17.0f, 1));
        uff uffVar = new uff(activity);
        this.d = uffVar;
        uffVar.setPadding(pm.M(10.0f), pm.M(5.0f), pm.M(10.0f), pm.M(7.0f));
        uffVar.setTypeface(pm.o());
        uffVar.setTextSize(1, 14.22f);
        uffVar.setText(rf6.M0(2131743323, null));
        linearLayout2.addView(uffVar, g2i.o(-2, 30));
        linearLayout2.addView(new Space(activity), g2i.p(-2, 1, 17.0f, 1));
        uff uffVar2 = new uff(activity);
        this.e = uffVar2;
        uffVar2.setPadding(pm.M(10.0f), pm.M(5.0f), pm.M(10.0f), pm.M(7.0f));
        uffVar2.setTypeface(pm.o());
        uffVar2.setTextSize(1, 14.22f);
        uffVar2.setText(rf6.M0(2131743313, null));
        linearLayout2.addView(uffVar2, g2i.o(-2, 30));
        linearLayout2.addView(new Space(activity), g2i.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, g2i.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, g2i.e(-1, -1, 119));
        updateColors();
    }

    public static String a(sff sffVar) {
        if (sffVar == null) {
            return "";
        }
        String str = sffVar.f;
        String valueOf = String.valueOf(sffVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return c50.i(valueOf, str);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = pm.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(pm.q.y, Integer.MIN_VALUE);
        LinearLayout linearLayout = this.a;
        linearLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight() + 1, 1073741824));
    }

    @Override
    public final void updateColors() {
        TextView textView;
        uff uffVar;
        uff uffVar2;
        float f;
        TextView textView2 = this.b;
        if (textView2 != null && (textView = this.c) != null && (uffVar = this.d) != null && (uffVar2 = this.e) != null) {
            textView2.setTextColor(ave.v0(null, ave.A6, false));
            textView.setTextColor(ave.v0(null, ave.s6, false));
            int i = ave.C6;
            uffVar.setTextColor(ave.v0(null, i, false));
            int v0 = ave.v0(null, i, false);
            float f2 = 0.15f;
            if (ave.I.o()) {
                f = 0.3f;
            } else {
                f = 0.15f;
            }
            int q1 = ave.q1(f, v0);
            if (uffVar.getBackground() != null) {
                if (q1 != this.f) {
                    ave.G1(uffVar.getBackground(), q1, true);
                }
            } else {
                uffVar.setBackground(ave.d0(q1, 7, pm.M(8.0f)));
            }
            int i2 = ave.k7;
            uffVar2.setTextColor(ave.v0(null, i2, false));
            int v02 = ave.v0(null, i2, false);
            if (ave.I.o()) {
                f2 = 0.3f;
            }
            int q12 = ave.q1(f2, v02);
            if (uffVar2.getBackground() != null) {
                if (q12 != this.h) {
                    ave.G1(uffVar2.getBackground(), q12, true);
                }
            } else {
                uffVar2.setBackground(ave.d0(q12, 7, pm.M(8.0f)));
            }
            this.f = q1;
            this.h = q12;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
