package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class so2 extends FrameLayout implements ssb {
    public final ne0 a;
    public final vsb b;
    public final TextView c;
    public final TextView d;

    public so2(Context context, vsb vsbVar) {
        super(context);
        this.b = vsbVar;
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(20.0f));
        addView(ne0Var, rxe.d(72, 72.0f, 49, 0.0f, 36.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        addView(textView, rxe.d(-1, -2.0f, 49, 24.0f, 123.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView2, rxe.d(-1, -2.0f, 49, 32.0f, 157.0f, 32.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.z6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = zsb.R0;
        ne0 ne0Var = this.a;
        is3.a(canvas, drawable, (ne0Var.getWidth() / 2.0f) + ne0Var.getLeft(), (ne0Var.getHeight() / 2.0f) + ne0Var.getTop(), ne0Var.getHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(218.0f), 1073741824));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        int i = zsb.G6;
        vsb vsbVar = this.b;
        this.c.setTextColor(zsb.v0(i, vsbVar));
        this.d.setTextColor(zsb.v0(zsb.z6, vsbVar));
    }
}
