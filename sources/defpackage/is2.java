package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class is2 extends FrameLayout implements e8c {
    public final yg0 a;
    public final h8c b;
    public final TextView c;
    public final TextView d;

    public is2(Context context, h8c h8cVar) {
        super(context);
        this.b = h8cVar;
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(20.0f));
        addView(yg0Var, mgf.d(72, 72.0f, 49, 0.0f, 36.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        addView(textView, mgf.d(-1, -2.0f, 49, 24.0f, 123.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView2, mgf.d(-1, -2.0f, 49, 32.0f, 157.0f, 32.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.t6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = l8c.P0;
        yg0 yg0Var = this.a;
        yx3.a(canvas, drawable, (yg0Var.getWidth() / 2.0f) + yg0Var.getLeft(), (yg0Var.getHeight() / 2.0f) + yg0Var.getTop(), yg0Var.getHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(218.0f), 1073741824));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        int i = l8c.A6;
        h8c h8cVar = this.b;
        this.c.setTextColor(l8c.u0(i, h8cVar));
        this.d.setTextColor(l8c.u0(l8c.t6, h8cVar));
    }
}
