package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class m42 extends FrameLayout implements c6c {
    public final f6c a;
    public final TextView b;
    public final TextView c;

    public m42(Context context, f6c f6cVar) {
        super(context);
        this.a = f6cVar;
        setPadding(0, cm.M(42.0f), 0, cm.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, zdf.r(-1, -2, 17));
        xf0 xf0Var = new xf0(context);
        xf0Var.setImageDrawable(new bi9(2131624331, cm.M(120.0f), cm.M(120.0f)));
        linearLayout.addView(xf0Var, zdf.t(120, 120, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        textView.setGravity(17);
        TextView m = wz8.m(linearLayout, textView, zdf.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        linearLayout.addView(m, zdf.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.s6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = j6c.A6;
        f6c f6cVar = this.a;
        this.b.setTextColor(j6c.u0(i, f6cVar));
        this.c.setTextColor(j6c.u0(j6c.s6, f6cVar));
    }
}
