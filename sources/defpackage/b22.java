package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class b22 extends FrameLayout implements hqb {
    public final kqb a;
    public final TextView b;
    public final TextView c;

    public b22(Context context, kqb kqbVar) {
        super(context);
        this.a = kqbVar;
        setPadding(0, gl.M(42.0f), 0, gl.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, que.r(-1, -2, 17));
        de0 de0Var = new de0(context);
        de0Var.setImageDrawable(new j49(2131624317, gl.M(120.0f), gl.M(120.0f)));
        linearLayout.addView(de0Var, que.t(120, 120, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        TextView m = km8.m(linearLayout, textView, que.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        linearLayout.addView(m, que.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.y6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = pqb.G6;
        kqb kqbVar = this.a;
        this.b.setTextColor(pqb.v0(i, kqbVar));
        this.c.setTextColor(pqb.v0(pqb.y6, kqbVar));
    }
}
