package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class vo2 extends FrameLayout implements tqb {
    public final df0 a;
    public final wqb b;
    public final TextView c;
    public final TextView d;

    public vo2(Context context, wqb wqbVar) {
        super(context);
        this.b = wqbVar;
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.setRoundRadius(hm.L(20.0f));
        addView(df0Var, dve.d(72, 72.0f, 49, 0.0f, 36.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        addView(textView, dve.d(-1, -2.0f, 49, 24.0f, 123.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(hm.L(2.0f), 1.0f);
        addView(textView2, dve.d(-1, -2.0f, 49, 32.0f, 157.0f, 32.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.z6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = brb.R0;
        df0 df0Var = this.a;
        is3.a(canvas, drawable, (df0Var.getWidth() / 2.0f) + df0Var.getLeft(), (df0Var.getHeight() / 2.0f) + df0Var.getTop(), df0Var.getHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(218.0f), 1073741824));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        int i = brb.G6;
        wqb wqbVar = this.b;
        this.c.setTextColor(brb.v0(i, wqbVar));
        this.d.setTextColor(brb.v0(brb.z6, wqbVar));
    }
}
