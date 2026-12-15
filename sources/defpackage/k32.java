package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class k32 extends FrameLayout implements vxb {
    public final yxb a;
    public final TextView b;
    public final TextView c;

    public k32(Context context, yxb yxbVar) {
        super(context);
        this.a = yxbVar;
        setPadding(0, bm.M(42.0f), 0, bm.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, h3f.r(-1, -2, 17));
        mf0 mf0Var = new mf0(context);
        mf0Var.setImageDrawable(new db9(2131624318, bm.M(120.0f), bm.M(120.0f)));
        linearLayout.addView(mf0Var, h3f.t(120, 120, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        TextView m = ct8.m(linearLayout, textView, h3f.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        linearLayout.addView(m, h3f.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.s6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = cyb.A6;
        yxb yxbVar = this.a;
        this.b.setTextColor(cyb.u0(i, yxbVar));
        this.c.setTextColor(cyb.u0(cyb.s6, yxbVar));
    }
}
