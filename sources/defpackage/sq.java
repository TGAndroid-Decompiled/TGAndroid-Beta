package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
public class sq extends SeekBar {
    public final tq a;

    public sq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968924);
        s9c.a(getContext(), this);
        tq tqVar = new tq(this);
        this.a = tqVar;
        tqVar.M(attributeSet, 2130968924);
    }

    @Override
    public void drawableStateChanged() {
        super.drawableStateChanged();
        tq tqVar = this.a;
        sq sqVar = tqVar.r;
        Drawable drawable = tqVar.s;
        if (drawable != null && drawable.isStateful() && drawable.setState(sqVar.getDrawableState())) {
            sqVar.invalidateDrawable(drawable);
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.a.s;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override
    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.a.h0(canvas);
    }
}
