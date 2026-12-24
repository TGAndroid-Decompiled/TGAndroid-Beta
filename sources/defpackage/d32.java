package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class d32 extends FrameLayout implements h0c {
    public final k0c a;
    public final TextView b;
    public final TextView c;

    public d32(Context context, k0c k0cVar) {
        super(context);
        this.a = k0cVar;
        setPadding(0, bm.M(42.0f), 0, bm.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, n6f.r(-1, -2, 17));
        mf0 mf0Var = new mf0(context);
        mf0Var.setImageDrawable(new cd9(2131624319, bm.M(120.0f), bm.M(120.0f)));
        linearLayout.addView(mf0Var, n6f.t(120, 120, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        TextView j = nu9.j(linearLayout, textView, n6f.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = j;
        j.setTextSize(1, 14.0f);
        j.setGravity(17);
        linearLayout.addView(j, n6f.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.s6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = p0c.A6;
        k0c k0cVar = this.a;
        this.b.setTextColor(p0c.u0(i, k0cVar));
        this.c.setTextColor(p0c.u0(p0c.s6, k0cVar));
    }
}
