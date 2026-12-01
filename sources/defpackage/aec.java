package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
public final class aec extends FrameLayout implements vsb {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final zdc d;
    public final zdc e;
    public int f;
    public int h;

    public aec(Activity activity) {
        super(activity);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setText(ve6.M0(2131743538, null));
        linearLayout.addView(textView, uxe.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(gl.O(2.0f), 1.0f);
        linearLayout.addView(textView2, uxe.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), uxe.p(-2, 1, 17.0f, 1));
        zdc zdcVar = new zdc(activity);
        this.d = zdcVar;
        zdcVar.setPadding(gl.M(10.0f), gl.M(5.0f), gl.M(10.0f), gl.M(7.0f));
        zdcVar.setTypeface(gl.o());
        zdcVar.setTextSize(1, 14.22f);
        zdcVar.setText(ve6.M0(2131743557, null));
        linearLayout2.addView(zdcVar, uxe.o(-2, 30));
        linearLayout2.addView(new Space(activity), uxe.p(-2, 1, 17.0f, 1));
        zdc zdcVar2 = new zdc(activity);
        this.e = zdcVar2;
        zdcVar2.setPadding(gl.M(10.0f), gl.M(5.0f), gl.M(10.0f), gl.M(7.0f));
        zdcVar2.setTypeface(gl.o());
        zdcVar2.setTextSize(1, 14.22f);
        zdcVar2.setText(ve6.M0(2131743547, null));
        linearLayout2.addView(zdcVar2, uxe.o(-2, 30));
        linearLayout2.addView(new Space(activity), uxe.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, uxe.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, uxe.e(-1, -1, 119));
        updateColors();
    }

    public static String a(xdc xdcVar) {
        if (xdcVar == null) {
            return "";
        }
        String str = xdcVar.f;
        String valueOf = String.valueOf(xdcVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return m00.i(valueOf, str);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = gl.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(gl.q.y, Integer.MIN_VALUE);
        LinearLayout linearLayout = this.a;
        linearLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight() + 1, 1073741824));
    }

    @Override
    public final void updateColors() {
        TextView textView;
        zdc zdcVar;
        zdc zdcVar2;
        float f;
        TextView textView2 = this.b;
        if (textView2 != null && (textView = this.c) != null && (zdcVar = this.d) != null && (zdcVar2 = this.e) != null) {
            textView2.setTextColor(ctb.w0(null, ctb.G6, false));
            textView.setTextColor(ctb.w0(null, ctb.y6, false));
            int i = ctb.I6;
            zdcVar.setTextColor(ctb.w0(null, i, false));
            int w0 = ctb.w0(null, i, false);
            float f2 = 0.15f;
            if (ctb.I.o()) {
                f = 0.3f;
            } else {
                f = 0.15f;
            }
            int p1 = ctb.p1(f, w0);
            if (zdcVar.getBackground() != null) {
                if (p1 != this.f) {
                    ctb.F1(zdcVar.getBackground(), p1, true);
                }
            } else {
                zdcVar.setBackground(ctb.f0(p1, 7, gl.M(8.0f)));
            }
            int i2 = ctb.q7;
            zdcVar2.setTextColor(ctb.w0(null, i2, false));
            int w02 = ctb.w0(null, i2, false);
            if (ctb.I.o()) {
                f2 = 0.3f;
            }
            int p12 = ctb.p1(f2, w02);
            if (zdcVar2.getBackground() != null) {
                if (p12 != this.h) {
                    ctb.F1(zdcVar2.getBackground(), p12, true);
                }
            } else {
                zdcVar2.setBackground(ctb.f0(p12, 7, gl.M(8.0f)));
            }
            this.f = p1;
            this.h = p12;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
