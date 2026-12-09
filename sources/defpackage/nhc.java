package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
public final class nhc extends FrameLayout implements fwb {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final mhc d;
    public final mhc e;
    public int f;
    public int h;

    public nhc(Activity activity) {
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
        textView.setText(kh6.M0(2131743479, null));
        linearLayout.addView(textView, k1f.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(bm.O(2.0f), 1.0f);
        linearLayout.addView(textView2, k1f.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), k1f.p(-2, 1, 17.0f, 1));
        mhc mhcVar = new mhc(activity);
        this.d = mhcVar;
        mhcVar.setPadding(bm.M(10.0f), bm.M(5.0f), bm.M(10.0f), bm.M(7.0f));
        mhcVar.setTypeface(bm.o());
        mhcVar.setTextSize(1, 14.22f);
        mhcVar.setText(kh6.M0(2131743498, null));
        linearLayout2.addView(mhcVar, k1f.o(-2, 30));
        linearLayout2.addView(new Space(activity), k1f.p(-2, 1, 17.0f, 1));
        mhc mhcVar2 = new mhc(activity);
        this.e = mhcVar2;
        mhcVar2.setPadding(bm.M(10.0f), bm.M(5.0f), bm.M(10.0f), bm.M(7.0f));
        mhcVar2.setTypeface(bm.o());
        mhcVar2.setTextSize(1, 14.22f);
        mhcVar2.setText(kh6.M0(2131743488, null));
        linearLayout2.addView(mhcVar2, k1f.o(-2, 30));
        linearLayout2.addView(new Space(activity), k1f.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, k1f.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, k1f.e(-1, -1, 119));
        updateColors();
    }

    public static String a(khc khcVar) {
        if (khcVar == null) {
            return "";
        }
        String str = khcVar.f;
        String valueOf = String.valueOf(khcVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return k10.i(valueOf, str);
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
        mhc mhcVar;
        mhc mhcVar2;
        float f;
        TextView textView2 = this.b;
        if (textView2 != null && (textView = this.c) != null && (mhcVar = this.d) != null && (mhcVar2 = this.e) != null) {
            textView2.setTextColor(nwb.x0(null, nwb.G6, false));
            textView.setTextColor(nwb.x0(null, nwb.y6, false));
            int i = nwb.I6;
            mhcVar.setTextColor(nwb.x0(null, i, false));
            int x0 = nwb.x0(null, i, false);
            float f2 = 0.15f;
            if (nwb.I.o()) {
                f = 0.3f;
            } else {
                f = 0.15f;
            }
            int r1 = nwb.r1(f, x0);
            if (mhcVar.getBackground() != null) {
                if (r1 != this.f) {
                    nwb.H1(mhcVar.getBackground(), r1, true);
                }
            } else {
                mhcVar.setBackground(nwb.f0(r1, 7, bm.M(8.0f)));
            }
            int i2 = nwb.q7;
            mhcVar2.setTextColor(nwb.x0(null, i2, false));
            int x02 = nwb.x0(null, i2, false);
            if (nwb.I.o()) {
                f2 = 0.3f;
            }
            int r12 = nwb.r1(f2, x02);
            if (mhcVar2.getBackground() != null) {
                if (r12 != this.h) {
                    nwb.H1(mhcVar2.getBackground(), r12, true);
                }
            } else {
                mhcVar2.setBackground(nwb.f0(r12, 7, bm.M(8.0f)));
            }
            this.f = r1;
            this.h = r12;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
