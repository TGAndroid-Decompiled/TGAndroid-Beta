package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class f32 extends FrameLayout implements evb {
    public final hvb a;
    public final TextView b;
    public final TextView c;

    public f32(Context context, hvb hvbVar) {
        super(context);
        this.a = hvbVar;
        setPadding(0, pl.M(42.0f), 0, pl.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, j0f.r(-1, -2, 17));
        bf0 bf0Var = new bf0(context);
        bf0Var.setImageDrawable(new u89(2131624317, pl.M(120.0f), pl.M(120.0f)));
        linearLayout.addView(bf0Var, j0f.t(120, 120, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        TextView m = xq8.m(linearLayout, textView, j0f.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        linearLayout.addView(m, j0f.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.y6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = lvb.G6;
        hvb hvbVar = this.a;
        this.b.setTextColor(lvb.v0(i, hvbVar));
        this.c.setTextColor(lvb.v0(lvb.y6, hvbVar));
    }
}
