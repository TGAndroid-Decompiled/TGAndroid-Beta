package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
public class qq extends SeekBar {
    public final rq a;

    public qq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968924);
        lzb.a(getContext(), this);
        rq rqVar = new rq(this);
        this.a = rqVar;
        rqVar.B(attributeSet, 2130968924);
    }

    @Override
    public void drawableStateChanged() {
        super.drawableStateChanged();
        rq rqVar = this.a;
        qq qqVar = rqVar.r;
        Drawable drawable = rqVar.s;
        if (drawable != null && drawable.isStateful() && drawable.setState(qqVar.getDrawableState())) {
            qqVar.invalidateDrawable(drawable);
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
        this.a.U(canvas);
    }
}
