package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class o32 extends FrameLayout implements fwb {
    public final iwb a;
    public final TextView b;
    public final TextView c;

    public o32(Context context, iwb iwbVar) {
        super(context);
        this.a = iwbVar;
        setPadding(0, bm.M(42.0f), 0, bm.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, k1f.r(-1, -2, 17));
        lf0 lf0Var = new lf0(context);
        lf0Var.setImageDrawable(new ia9(2131624318, bm.M(120.0f), bm.M(120.0f)));
        linearLayout.addView(lf0Var, k1f.t(120, 120, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        TextView m = js8.m(linearLayout, textView, k1f.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        linearLayout.addView(m, k1f.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.y6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = nwb.G6;
        iwb iwbVar = this.a;
        this.b.setTextColor(nwb.w0(i, iwbVar));
        this.c.setTextColor(nwb.w0(nwb.y6, iwbVar));
    }
}
