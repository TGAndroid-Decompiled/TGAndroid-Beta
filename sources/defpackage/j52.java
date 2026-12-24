package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class j52 extends FrameLayout implements e8c {
    public final h8c a;
    public final TextView b;
    public final TextView c;

    public j52(Context context, h8c h8cVar) {
        super(context);
        this.a = h8cVar;
        setPadding(0, cn.M(42.0f), 0, cn.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, mgf.r(-1, -2, 17));
        yg0 yg0Var = new yg0(context);
        yg0Var.setImageDrawable(new vj9(2131624332, cn.M(120.0f), cn.M(120.0f)));
        linearLayout.addView(yg0Var, mgf.t(120, 120, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        TextView l = dg9.l(linearLayout, textView, mgf.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = l;
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        linearLayout.addView(l, mgf.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.s6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = l8c.A6;
        h8c h8cVar = this.a;
        this.b.setTextColor(l8c.u0(i, h8cVar));
        this.c.setTextColor(l8c.u0(l8c.s6, h8cVar));
    }
}
