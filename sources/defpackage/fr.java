package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
public class fr extends SeekBar {
    public final gr a;

    public fr(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968924);
        xxe.a(getContext(), this);
        gr grVar = new gr(this);
        this.a = grVar;
        grVar.e0(attributeSet, 2130968924);
    }

    @Override
    public void drawableStateChanged() {
        super.drawableStateChanged();
        gr grVar = this.a;
        fr frVar = grVar.r;
        Drawable drawable = grVar.s;
        if (drawable != null && drawable.isStateful() && drawable.setState(frVar.getDrawableState())) {
            frVar.invalidateDrawable(drawable);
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
        this.a.B0(canvas);
    }
}
