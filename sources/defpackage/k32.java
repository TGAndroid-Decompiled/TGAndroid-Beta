package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class k32 extends FrameLayout implements bwb {
    public final ewb a;
    public final TextView b;
    public final TextView c;

    public k32(Context context, ewb ewbVar) {
        super(context);
        this.a = ewbVar;
        setPadding(0, am.M(42.0f), 0, am.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, b1f.r(-1, -2, 17));
        lf0 lf0Var = new lf0(context);
        lf0Var.setImageDrawable(new z99(2131624318, am.M(120.0f), am.M(120.0f)));
        linearLayout.addView(lf0Var, b1f.t(120, 120, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        textView.setGravity(17);
        TextView m = zr8.m(linearLayout, textView, b1f.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        linearLayout.addView(m, b1f.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.y6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = jwb.G6;
        ewb ewbVar = this.a;
        this.b.setTextColor(jwb.w0(i, ewbVar));
        this.c.setTextColor(jwb.w0(jwb.y6, ewbVar));
    }
}
