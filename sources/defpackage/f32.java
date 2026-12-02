package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class f32 extends FrameLayout implements ptb {
    public final stb a;
    public final TextView b;
    public final TextView c;

    public f32(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        setPadding(0, ol.M(42.0f), 0, ol.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, tye.r(-1, -2, 17));
        af0 af0Var = new af0(context);
        af0Var.setImageDrawable(new l79(2131624317, ol.M(120.0f), ol.M(120.0f)));
        linearLayout.addView(af0Var, tye.t(120, 120, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        TextView m = op8.m(linearLayout, textView, tye.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        linearLayout.addView(m, tye.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.y6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = xtb.G6;
        stb stbVar = this.a;
        this.b.setTextColor(xtb.v0(i, stbVar));
        this.c.setTextColor(xtb.v0(xtb.y6, stbVar));
    }
}
