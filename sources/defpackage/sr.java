package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
public class sr extends SeekBar {
    public final tr a;

    public sr(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968924);
        ubc.a(getContext(), this);
        tr trVar = new tr(this);
        this.a = trVar;
        trVar.V(attributeSet, 2130968924);
    }

    @Override
    public void drawableStateChanged() {
        super.drawableStateChanged();
        tr trVar = this.a;
        sr srVar = trVar.r;
        Drawable drawable = trVar.s;
        if (drawable != null && drawable.isStateful() && drawable.setState(srVar.getDrawableState())) {
            srVar.invalidateDrawable(drawable);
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
        this.a.j0(canvas);
    }
}
