package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class k32 extends FrameLayout implements kvb {
    public final nvb a;
    public final TextView b;
    public final TextView c;

    public k32(Context context, nvb nvbVar) {
        super(context);
        this.a = nvbVar;
        setPadding(0, ul.M(42.0f), 0, ul.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, n0f.r(-1, -2, 17));
        gf0 gf0Var = new gf0(context);
        gf0Var.setImageDrawable(new d99(2131624318, ul.M(120.0f), ul.M(120.0f)));
        linearLayout.addView(gf0Var, n0f.t(120, 120, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        textView.setGravity(17);
        TextView m = er8.m(linearLayout, textView, n0f.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        linearLayout.addView(m, n0f.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.y6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = svb.G6;
        nvb nvbVar = this.a;
        this.b.setTextColor(svb.w0(i, nvbVar));
        this.c.setTextColor(svb.w0(svb.y6, nvbVar));
    }
}
