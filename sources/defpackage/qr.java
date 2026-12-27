package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
public class qr extends SeekBar {
    public final rr a;

    public qr(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968924);
        yud.a(getContext(), this);
        rr rrVar = new rr(this);
        this.a = rrVar;
        rrVar.W(attributeSet, 2130968924);
    }

    @Override
    public void drawableStateChanged() {
        super.drawableStateChanged();
        rr rrVar = this.a;
        qr qrVar = rrVar.r;
        Drawable drawable = rrVar.s;
        if (drawable != null && drawable.isStateful() && drawable.setState(qrVar.getDrawableState())) {
            qrVar.invalidateDrawable(drawable);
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
        this.a.i0(canvas);
    }
}
