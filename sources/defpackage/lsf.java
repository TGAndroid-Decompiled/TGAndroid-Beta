package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class lsf extends FrameLayout implements tie {
    public final wie a;
    public final cg0 b;
    public final TextView c;
    public final TextView d;

    public lsf(Context context, wie wieVar) {
        super(context);
        this.a = wieVar;
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(10.0f));
        addView(cg0Var, nqh.d(28, 28.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, nqh.d(-1, -2.0f, 23, 62.0f, 0.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView l = g59.l(linearLayout, textView, nqh.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        this.d = l;
        l.setTextSize(1, 14.0f);
        linearLayout.addView(l, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.t6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(58.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int i = aje.A6;
        wie wieVar = this.a;
        this.c.setTextColor(aje.u0(i, wieVar));
        this.d.setTextColor(aje.u0(aje.t6, wieVar));
    }
}
