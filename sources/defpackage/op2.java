package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class op2 extends FrameLayout implements bwb {
    public final lf0 a;
    public final ewb b;
    public final TextView c;
    public final TextView d;

    public op2(Context context, ewb ewbVar) {
        super(context);
        this.b = ewbVar;
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(am.M(20.0f));
        addView(lf0Var, b1f.d(72, 72.0f, 49, 0.0f, 36.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(am.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        addView(textView, b1f.d(-1, -2.0f, 49, 24.0f, 123.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(am.M(2.0f), 1.0f);
        addView(textView2, b1f.d(-1, -2.0f, 49, 32.0f, 157.0f, 32.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.z6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = jwb.R0;
        lf0 lf0Var = this.a;
        kt3.a(canvas, drawable, (lf0Var.getWidth() / 2.0f) + lf0Var.getLeft(), (lf0Var.getHeight() / 2.0f) + lf0Var.getTop(), lf0Var.getHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(218.0f), 1073741824));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        int i = jwb.G6;
        ewb ewbVar = this.b;
        this.c.setTextColor(jwb.w0(i, ewbVar));
        this.d.setTextColor(jwb.w0(jwb.z6, ewbVar));
    }
}
