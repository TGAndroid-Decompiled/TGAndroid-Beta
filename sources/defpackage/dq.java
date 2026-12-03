package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
public class dq extends SeekBar {
    public final eq a;

    public dq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968924);
        ywb.a(getContext(), this);
        eq eqVar = new eq(this);
        this.a = eqVar;
        eqVar.D(attributeSet, 2130968924);
    }

    @Override
    public void drawableStateChanged() {
        super.drawableStateChanged();
        eq eqVar = this.a;
        dq dqVar = eqVar.r;
        Drawable drawable = eqVar.s;
        if (drawable != null && drawable.isStateful() && drawable.setState(dqVar.getDrawableState())) {
            dqVar.invalidateDrawable(drawable);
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
        this.a.W(canvas);
    }
}
