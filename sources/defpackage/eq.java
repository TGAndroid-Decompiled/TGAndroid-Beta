package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
public class eq extends SeekBar {
    public final fq a;

    public eq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968924);
        pyb.a(getContext(), this);
        fq fqVar = new fq(this);
        this.a = fqVar;
        fqVar.E(attributeSet, 2130968924);
    }

    @Override
    public void drawableStateChanged() {
        super.drawableStateChanged();
        fq fqVar = this.a;
        eq eqVar = fqVar.r;
        Drawable drawable = fqVar.s;
        if (drawable != null && drawable.isStateful() && drawable.setState(eqVar.getDrawableState())) {
            eqVar.invalidateDrawable(drawable);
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
