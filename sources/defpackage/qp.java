package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
public class qp extends SeekBar {
    public final rp a;

    public qp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968924);
        bwb.a(getContext(), this);
        rp rpVar = new rp(this);
        this.a = rpVar;
        rpVar.z(attributeSet, 2130968924);
    }

    @Override
    public void drawableStateChanged() {
        super.drawableStateChanged();
        rp rpVar = this.a;
        qp qpVar = rpVar.r;
        Drawable drawable = rpVar.s;
        if (drawable != null && drawable.isStateful() && drawable.setState(qpVar.getDrawableState())) {
            qpVar.invalidateDrawable(drawable);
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
