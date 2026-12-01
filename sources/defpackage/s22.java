package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class s22 extends FrameLayout implements ssb {
    public final vsb a;
    public final TextView b;
    public final TextView c;

    public s22(Context context, vsb vsbVar) {
        super(context);
        this.a = vsbVar;
        setPadding(0, gl.M(42.0f), 0, gl.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, rxe.r(-1, -2, 17));
        ne0 ne0Var = new ne0(context);
        ne0Var.setImageDrawable(new o69(2131624317, gl.M(120.0f), gl.M(120.0f)));
        linearLayout.addView(ne0Var, rxe.t(120, 120, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        TextView m = vo8.m(linearLayout, textView, rxe.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        linearLayout.addView(m, rxe.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.y6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = zsb.G6;
        vsb vsbVar = this.a;
        this.b.setTextColor(zsb.v0(i, vsbVar));
        this.c.setTextColor(zsb.v0(zsb.y6, vsbVar));
    }
}
