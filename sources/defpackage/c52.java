package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class c52 extends FrameLayout implements hrd {
    public final krd a;
    public final TextView b;
    public final TextView c;

    public c52(Context context, krd krdVar) {
        super(context);
        this.a = krdVar;
        setPadding(0, an.M(42.0f), 0, an.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, tzg.r(-1, -2, 17));
        vg0 vg0Var = new vg0(context);
        vg0Var.setImageDrawable(new qj9(2131624332, an.M(120.0f), an.M(120.0f)));
        linearLayout.addView(vg0Var, tzg.t(120, 120, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        TextView l = de9.l(linearLayout, textView, tzg.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = l;
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        linearLayout.addView(l, tzg.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.s6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = ord.A6;
        krd krdVar = this.a;
        this.b.setTextColor(ord.u0(i, krdVar));
        this.c.setTextColor(ord.u0(ord.s6, krdVar));
    }
}
