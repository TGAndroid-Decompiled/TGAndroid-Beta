package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class b22 extends FrameLayout implements tue {
    public final wue a;
    public final TextView b;
    public final TextView c;

    public b22(Context context, wue wueVar) {
        super(context);
        this.a = wueVar;
        setPadding(0, pm.M(42.0f), 0, pm.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, g2i.r(-1, -2, 17));
        wf0 wf0Var = new wf0(context);
        wf0Var.setImageDrawable(new a79(2131624332, pm.M(120.0f), pm.M(120.0f)));
        linearLayout.addView(wf0Var, g2i.t(120, 120, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        TextView l = dd8.l(linearLayout, textView, g2i.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = l;
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        linearLayout.addView(l, g2i.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.s6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = ave.A6;
        wue wueVar = this.a;
        this.b.setTextColor(ave.u0(i, wueVar));
        this.c.setTextColor(ave.u0(ave.s6, wueVar));
    }
}
