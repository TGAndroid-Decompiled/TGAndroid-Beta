package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class k32 extends FrameLayout implements xxb {
    public final ayb a;
    public final TextView b;
    public final TextView c;

    public k32(Context context, ayb aybVar) {
        super(context);
        this.a = aybVar;
        setPadding(0, bm.M(42.0f), 0, bm.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, j3f.r(-1, -2, 17));
        mf0 mf0Var = new mf0(context);
        mf0Var.setImageDrawable(new eb9(2131624318, bm.M(120.0f), bm.M(120.0f)));
        linearLayout.addView(mf0Var, j3f.t(120, 120, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        TextView m = dt8.m(linearLayout, textView, j3f.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        linearLayout.addView(m, j3f.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.s6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = eyb.A6;
        ayb aybVar = this.a;
        this.b.setTextColor(eyb.u0(i, aybVar));
        this.c.setTextColor(eyb.u0(eyb.s6, aybVar));
    }
}
