package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
public final class vrc extends FrameLayout implements c6c {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final urc d;
    public final urc e;
    public int f;
    public int h;

    public vrc(Activity activity) {
        super(activity);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cm.o());
        textView.setText(on6.M0(2131743413, null));
        linearLayout.addView(textView, zdf.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(cm.O(2.0f), 1.0f);
        linearLayout.addView(textView2, zdf.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), zdf.p(-2, 1, 17.0f, 1));
        urc urcVar = new urc(activity);
        this.d = urcVar;
        urcVar.setPadding(cm.M(10.0f), cm.M(5.0f), cm.M(10.0f), cm.M(7.0f));
        urcVar.setTypeface(cm.o());
        urcVar.setTextSize(1, 14.22f);
        urcVar.setText(on6.M0(2131743432, null));
        linearLayout2.addView(urcVar, zdf.o(-2, 30));
        linearLayout2.addView(new Space(activity), zdf.p(-2, 1, 17.0f, 1));
        urc urcVar2 = new urc(activity);
        this.e = urcVar2;
        urcVar2.setPadding(cm.M(10.0f), cm.M(5.0f), cm.M(10.0f), cm.M(7.0f));
        urcVar2.setTypeface(cm.o());
        urcVar2.setTextSize(1, 14.22f);
        urcVar2.setText(on6.M0(2131743422, null));
        linearLayout2.addView(urcVar2, zdf.o(-2, 30));
        linearLayout2.addView(new Space(activity), zdf.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, zdf.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, zdf.e(-1, -1, 119));
        updateColors();
    }

    public static String a(rrc rrcVar) {
        if (rrcVar == null) {
            return "";
        }
        String str = rrcVar.f;
        String valueOf = String.valueOf(rrcVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return y40.i(valueOf, str);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = cm.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(cm.q.y, Integer.MIN_VALUE);
        LinearLayout linearLayout = this.a;
        linearLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight() + 1, 1073741824));
    }

    @Override
    public final void updateColors() {
        TextView textView;
        urc urcVar;
        urc urcVar2;
        float f;
        TextView textView2 = this.b;
        if (textView2 != null && (textView = this.c) != null && (urcVar = this.d) != null && (urcVar2 = this.e) != null) {
            textView2.setTextColor(j6c.v0(null, j6c.A6, false));
            textView.setTextColor(j6c.v0(null, j6c.s6, false));
            int i = j6c.C6;
            urcVar.setTextColor(j6c.v0(null, i, false));
            int v0 = j6c.v0(null, i, false);
            float f2 = 0.15f;
            if (j6c.I.o()) {
                f = 0.3f;
            } else {
                f = 0.15f;
            }
            int p1 = j6c.p1(f, v0);
            if (urcVar.getBackground() != null) {
                if (p1 != this.f) {
                    j6c.F1(urcVar.getBackground(), p1, true);
                }
            } else {
                urcVar.setBackground(j6c.c0(p1, 7, cm.M(8.0f)));
            }
            int i2 = j6c.k7;
            urcVar2.setTextColor(j6c.v0(null, i2, false));
            int v02 = j6c.v0(null, i2, false);
            if (j6c.I.o()) {
                f2 = 0.3f;
            }
            int p12 = j6c.p1(f2, v02);
            if (urcVar2.getBackground() != null) {
                if (p12 != this.h) {
                    j6c.F1(urcVar2.getBackground(), p12, true);
                }
            } else {
                urcVar2.setBackground(j6c.c0(p12, 7, cm.M(8.0f)));
            }
            this.f = p1;
            this.h = p12;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
