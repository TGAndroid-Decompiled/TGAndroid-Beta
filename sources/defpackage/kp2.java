package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class kp2 extends FrameLayout implements kvb {
    public final gf0 a;
    public final nvb b;
    public final TextView c;
    public final TextView d;

    public kp2(Context context, nvb nvbVar) {
        super(context);
        this.b = nvbVar;
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        gf0Var.setRoundRadius(ul.M(20.0f));
        addView(gf0Var, n0f.d(72, 72.0f, 49, 0.0f, 36.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(ul.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        addView(textView, n0f.d(-1, -2.0f, 49, 24.0f, 123.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(ul.M(2.0f), 1.0f);
        addView(textView2, n0f.d(-1, -2.0f, 49, 32.0f, 157.0f, 32.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.z6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = svb.R0;
        gf0 gf0Var = this.a;
        it3.a(canvas, drawable, (gf0Var.getWidth() / 2.0f) + gf0Var.getLeft(), (gf0Var.getHeight() / 2.0f) + gf0Var.getTop(), gf0Var.getHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(218.0f), 1073741824));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        int i = svb.G6;
        nvb nvbVar = this.b;
        this.c.setTextColor(svb.w0(i, nvbVar));
        this.d.setTextColor(svb.w0(svb.z6, nvbVar));
    }
}
