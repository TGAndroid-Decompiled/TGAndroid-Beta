package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class rid extends FrameLayout implements e8c {
    public final h8c a;
    public final yg0 b;
    public final TextView c;
    public final TextView d;

    public rid(Context context, h8c h8cVar) {
        super(context);
        this.a = h8cVar;
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(10.0f));
        addView(yg0Var, mgf.d(28, 28.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, mgf.d(-1, -2.0f, 23, 62.0f, 0.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView l = dg9.l(linearLayout, textView, mgf.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        this.d = l;
        l.setTextSize(1, 14.0f);
        linearLayout.addView(l, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.t6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(58.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int i = l8c.A6;
        h8c h8cVar = this.a;
        this.c.setTextColor(l8c.u0(i, h8cVar));
        this.d.setTextColor(l8c.u0(l8c.t6, h8cVar));
    }
}
