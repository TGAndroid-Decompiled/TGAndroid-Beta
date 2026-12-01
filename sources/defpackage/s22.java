package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class s22 extends FrameLayout implements vsb {
    public final ysb a;
    public final TextView b;
    public final TextView c;

    public s22(Context context, ysb ysbVar) {
        super(context);
        this.a = ysbVar;
        setPadding(0, gl.M(42.0f), 0, gl.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, uxe.r(-1, -2, 17));
        ne0 ne0Var = new ne0(context);
        ne0Var.setImageDrawable(new r69(2131624317, gl.M(120.0f), gl.M(120.0f)));
        linearLayout.addView(ne0Var, uxe.t(120, 120, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        TextView m = yo8.m(linearLayout, textView, uxe.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        linearLayout.addView(m, uxe.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.y6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = ctb.G6;
        ysb ysbVar = this.a;
        this.b.setTextColor(ctb.v0(i, ysbVar));
        this.c.setTextColor(ctb.v0(ctb.y6, ysbVar));
    }
}
