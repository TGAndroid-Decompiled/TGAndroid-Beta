package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class m0d extends FrameLayout implements xsb {
    public final atb a;
    public final ne0 b;
    public final TextView c;
    public final TextView d;

    public m0d(Context context, atb atbVar) {
        super(context);
        this.a = atbVar;
        ne0 ne0Var = new ne0(context);
        this.b = ne0Var;
        ne0Var.setRoundRadius(gl.M(10.0f));
        addView(ne0Var, vxe.d(28, 28.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, vxe.d(-1, -2.0f, 23, 62.0f, 0.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = zo8.m(linearLayout, textView, vxe.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        this.d = m;
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.z6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(58.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int i = etb.G6;
        atb atbVar = this.a;
        this.c.setTextColor(etb.v0(i, atbVar));
        this.d.setTextColor(etb.v0(etb.z6, atbVar));
    }
}
