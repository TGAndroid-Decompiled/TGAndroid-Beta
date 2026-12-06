package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
public final class tgc extends FrameLayout implements kvb {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final sgc d;
    public final sgc e;
    public int f;
    public int h;

    public tgc(Activity activity) {
        super(activity);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ul.o());
        textView.setText(fg6.M0(2131743488, null));
        linearLayout.addView(textView, n0f.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(ul.O(2.0f), 1.0f);
        linearLayout.addView(textView2, n0f.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), n0f.p(-2, 1, 17.0f, 1));
        sgc sgcVar = new sgc(activity);
        this.d = sgcVar;
        sgcVar.setPadding(ul.M(10.0f), ul.M(5.0f), ul.M(10.0f), ul.M(7.0f));
        sgcVar.setTypeface(ul.o());
        sgcVar.setTextSize(1, 14.22f);
        sgcVar.setText(fg6.M0(2131743507, null));
        linearLayout2.addView(sgcVar, n0f.o(-2, 30));
        linearLayout2.addView(new Space(activity), n0f.p(-2, 1, 17.0f, 1));
        sgc sgcVar2 = new sgc(activity);
        this.e = sgcVar2;
        sgcVar2.setPadding(ul.M(10.0f), ul.M(5.0f), ul.M(10.0f), ul.M(7.0f));
        sgcVar2.setTypeface(ul.o());
        sgcVar2.setTextSize(1, 14.22f);
        sgcVar2.setText(fg6.M0(2131743497, null));
        linearLayout2.addView(sgcVar2, n0f.o(-2, 30));
        linearLayout2.addView(new Space(activity), n0f.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, n0f.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, n0f.e(-1, -1, 119));
        updateColors();
    }

    public static String a(qgc qgcVar) {
        if (qgcVar == null) {
            return "";
        }
        String str = qgcVar.f;
        String valueOf = String.valueOf(qgcVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return f10.i(valueOf, str);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = ul.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(ul.q.y, Integer.MIN_VALUE);
        LinearLayout linearLayout = this.a;
        linearLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight() + 1, 1073741824));
    }

    @Override
    public final void updateColors() {
        TextView textView;
        sgc sgcVar;
        sgc sgcVar2;
        float f;
        TextView textView2 = this.b;
        if (textView2 != null && (textView = this.c) != null && (sgcVar = this.d) != null && (sgcVar2 = this.e) != null) {
            textView2.setTextColor(svb.x0(null, svb.G6, false));
            textView.setTextColor(svb.x0(null, svb.y6, false));
            int i = svb.I6;
            sgcVar.setTextColor(svb.x0(null, i, false));
            int x0 = svb.x0(null, i, false);
            float f2 = 0.15f;
            if (svb.I.o()) {
                f = 0.3f;
            } else {
                f = 0.15f;
            }
            int r1 = svb.r1(f, x0);
            if (sgcVar.getBackground() != null) {
                if (r1 != this.f) {
                    svb.H1(sgcVar.getBackground(), r1, true);
                }
            } else {
                sgcVar.setBackground(svb.f0(r1, 7, ul.M(8.0f)));
            }
            int i2 = svb.q7;
            sgcVar2.setTextColor(svb.x0(null, i2, false));
            int x02 = svb.x0(null, i2, false);
            if (svb.I.o()) {
                f2 = 0.3f;
            }
            int r12 = svb.r1(f2, x02);
            if (sgcVar2.getBackground() != null) {
                if (r12 != this.h) {
                    svb.H1(sgcVar2.getBackground(), r12, true);
                }
            } else {
                sgcVar2.setBackground(svb.f0(r12, 7, ul.M(8.0f)));
            }
            this.f = r1;
            this.h = r12;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
