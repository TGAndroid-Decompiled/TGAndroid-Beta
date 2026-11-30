package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
public final class obc extends FrameLayout implements hqb {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final nbc d;
    public final nbc e;
    public int f;
    public int h;

    public obc(Activity activity) {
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
        textView.setText(sc6.M0(2131743538, null));
        linearLayout.addView(textView, que.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(gl.O(2.0f), 1.0f);
        linearLayout.addView(textView2, que.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), que.p(-2, 1, 17.0f, 1));
        nbc nbcVar = new nbc(activity);
        this.d = nbcVar;
        nbcVar.setPadding(gl.M(10.0f), gl.M(5.0f), gl.M(10.0f), gl.M(7.0f));
        nbcVar.setTypeface(gl.o());
        nbcVar.setTextSize(1, 14.22f);
        nbcVar.setText(sc6.M0(2131743557, null));
        linearLayout2.addView(nbcVar, que.o(-2, 30));
        linearLayout2.addView(new Space(activity), que.p(-2, 1, 17.0f, 1));
        nbc nbcVar2 = new nbc(activity);
        this.e = nbcVar2;
        nbcVar2.setPadding(gl.M(10.0f), gl.M(5.0f), gl.M(10.0f), gl.M(7.0f));
        nbcVar2.setTypeface(gl.o());
        nbcVar2.setTextSize(1, 14.22f);
        nbcVar2.setText(sc6.M0(2131743547, null));
        linearLayout2.addView(nbcVar2, que.o(-2, 30));
        linearLayout2.addView(new Space(activity), que.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, que.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, que.e(-1, -1, 119));
        updateColors();
    }

    public static String a(lbc lbcVar) {
        if (lbcVar == null) {
            return "";
        }
        String str = lbcVar.f;
        String valueOf = String.valueOf(lbcVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return b00.i(valueOf, str);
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
        nbc nbcVar;
        nbc nbcVar2;
        float f;
        TextView textView2 = this.b;
        if (textView2 != null && (textView = this.c) != null && (nbcVar = this.d) != null && (nbcVar2 = this.e) != null) {
            textView2.setTextColor(pqb.w0(null, pqb.G6, false));
            textView.setTextColor(pqb.w0(null, pqb.y6, false));
            int i = pqb.I6;
            nbcVar.setTextColor(pqb.w0(null, i, false));
            int w0 = pqb.w0(null, i, false);
            float f2 = 0.15f;
            if (pqb.I.o()) {
                f = 0.3f;
            } else {
                f = 0.15f;
            }
            int p1 = pqb.p1(f, w0);
            if (nbcVar.getBackground() != null) {
                if (p1 != this.f) {
                    pqb.F1(nbcVar.getBackground(), p1, true);
                }
            } else {
                nbcVar.setBackground(pqb.f0(p1, 7, gl.M(8.0f)));
            }
            int i2 = pqb.q7;
            nbcVar2.setTextColor(pqb.w0(null, i2, false));
            int w02 = pqb.w0(null, i2, false);
            if (pqb.I.o()) {
                f2 = 0.3f;
            }
            int p12 = pqb.p1(f2, w02);
            if (nbcVar2.getBackground() != null) {
                if (p12 != this.h) {
                    pqb.F1(nbcVar2.getBackground(), p12, true);
                }
            } else {
                nbcVar2.setBackground(pqb.f0(p12, 7, gl.M(8.0f)));
            }
            this.f = p1;
            this.h = p12;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
