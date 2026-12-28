package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
public class dr extends SeekBar {
    public final er a;

    public dr(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968924);
        dme.a(getContext(), this);
        er erVar = new er(this);
        this.a = erVar;
        erVar.V(attributeSet, 2130968924);
    }

    @Override
    public void drawableStateChanged() {
        super.drawableStateChanged();
        er erVar = this.a;
        dr drVar = erVar.r;
        Drawable drawable = erVar.s;
        if (drawable != null && drawable.isStateful() && drawable.setState(drVar.getDrawableState())) {
            drVar.invalidateDrawable(drawable);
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
        this.a.x0(canvas);
    }
}
