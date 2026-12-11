package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
public final class chc extends FrameLayout implements bwb {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final bhc d;
    public final bhc e;
    public int f;
    public int h;

    public chc(Activity activity) {
        super(activity);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(am.o());
        textView.setText(jh6.M0(2131743465, null));
        linearLayout.addView(textView, b1f.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(am.O(2.0f), 1.0f);
        linearLayout.addView(textView2, b1f.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), b1f.p(-2, 1, 17.0f, 1));
        bhc bhcVar = new bhc(activity);
        this.d = bhcVar;
        bhcVar.setPadding(am.M(10.0f), am.M(5.0f), am.M(10.0f), am.M(7.0f));
        bhcVar.setTypeface(am.o());
        bhcVar.setTextSize(1, 14.22f);
        bhcVar.setText(jh6.M0(2131743484, null));
        linearLayout2.addView(bhcVar, b1f.o(-2, 30));
        linearLayout2.addView(new Space(activity), b1f.p(-2, 1, 17.0f, 1));
        bhc bhcVar2 = new bhc(activity);
        this.e = bhcVar2;
        bhcVar2.setPadding(am.M(10.0f), am.M(5.0f), am.M(10.0f), am.M(7.0f));
        bhcVar2.setTypeface(am.o());
        bhcVar2.setTextSize(1, 14.22f);
        bhcVar2.setText(jh6.M0(2131743474, null));
        linearLayout2.addView(bhcVar2, b1f.o(-2, 30));
        linearLayout2.addView(new Space(activity), b1f.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, b1f.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, b1f.e(-1, -1, 119));
        updateColors();
    }

    public static String a(ygc ygcVar) {
        if (ygcVar == null) {
            return "";
        }
        String str = ygcVar.f;
        String valueOf = String.valueOf(ygcVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return j10.i(valueOf, str);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = am.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(am.q.y, Integer.MIN_VALUE);
        LinearLayout linearLayout = this.a;
        linearLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight() + 1, 1073741824));
    }

    @Override
    public final void updateColors() {
        TextView textView;
        bhc bhcVar;
        bhc bhcVar2;
        float f;
        TextView textView2 = this.b;
        if (textView2 != null && (textView = this.c) != null && (bhcVar = this.d) != null && (bhcVar2 = this.e) != null) {
            textView2.setTextColor(jwb.x0(null, jwb.G6, false));
            textView.setTextColor(jwb.x0(null, jwb.y6, false));
            int i = jwb.I6;
            bhcVar.setTextColor(jwb.x0(null, i, false));
            int x0 = jwb.x0(null, i, false);
            float f2 = 0.15f;
            if (jwb.I.o()) {
                f = 0.3f;
            } else {
                f = 0.15f;
            }
            int r1 = jwb.r1(f, x0);
            if (bhcVar.getBackground() != null) {
                if (r1 != this.f) {
                    jwb.H1(bhcVar.getBackground(), r1, true);
                }
            } else {
                bhcVar.setBackground(jwb.f0(r1, 7, am.M(8.0f)));
            }
            int i2 = jwb.q7;
            bhcVar2.setTextColor(jwb.x0(null, i2, false));
            int x02 = jwb.x0(null, i2, false);
            if (jwb.I.o()) {
                f2 = 0.3f;
            }
            int r12 = jwb.r1(f2, x02);
            if (bhcVar2.getBackground() != null) {
                if (r12 != this.h) {
                    jwb.H1(bhcVar2.getBackground(), r12, true);
                }
            } else {
                bhcVar2.setBackground(jwb.f0(r12, 7, am.M(8.0f)));
            }
            this.f = r1;
            this.h = r12;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
