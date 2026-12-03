package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class g32 extends FrameLayout implements ptb {
    public final stb a;
    public final TextView b;
    public final TextView c;

    public g32(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        setPadding(0, pl.M(42.0f), 0, pl.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, sye.r(-1, -2, 17));
        bf0 bf0Var = new bf0(context);
        bf0Var.setImageDrawable(new l79(2131624317, pl.M(120.0f), pl.M(120.0f)));
        linearLayout.addView(bf0Var, sye.t(120, 120, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        TextView m = op8.m(linearLayout, textView, sye.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        linearLayout.addView(m, sye.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.y6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = wtb.G6;
        stb stbVar = this.a;
        this.b.setTextColor(wtb.v0(i, stbVar));
        this.c.setTextColor(wtb.v0(wtb.y6, stbVar));
    }
}
