package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class fr2 extends FrameLayout implements c6c {
    public final xf0 a;
    public final f6c b;
    public final TextView c;
    public final TextView d;

    public fr2(Context context, f6c f6cVar) {
        super(context);
        this.b = f6cVar;
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        xf0Var.setRoundRadius(cm.M(20.0f));
        addView(xf0Var, zdf.d(72, 72.0f, 49, 0.0f, 36.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        addView(textView, zdf.d(-1, -2.0f, 49, 24.0f, 123.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(cm.M(2.0f), 1.0f);
        addView(textView2, zdf.d(-1, -2.0f, 49, 32.0f, 157.0f, 32.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.t6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = j6c.P0;
        xf0 xf0Var = this.a;
        rw3.a(canvas, drawable, (xf0Var.getWidth() / 2.0f) + xf0Var.getLeft(), (xf0Var.getHeight() / 2.0f) + xf0Var.getTop(), xf0Var.getHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(218.0f), 1073741824));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        int i = j6c.A6;
        f6c f6cVar = this.b;
        this.c.setTextColor(j6c.u0(i, f6cVar));
        this.d.setTextColor(j6c.u0(j6c.t6, f6cVar));
    }
}
