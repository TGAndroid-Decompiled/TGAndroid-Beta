package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
public class jq extends SeekBar {
    public final kq a;

    public jq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968924);
        wyb.a(getContext(), this);
        kq kqVar = new kq(this);
        this.a = kqVar;
        kqVar.B(attributeSet, 2130968924);
    }

    @Override
    public void drawableStateChanged() {
        super.drawableStateChanged();
        kq kqVar = this.a;
        jq jqVar = kqVar.r;
        Drawable drawable = kqVar.s;
        if (drawable != null && drawable.isStateful() && drawable.setState(jqVar.getDrawableState())) {
            jqVar.invalidateDrawable(drawable);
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
        this.a.T(canvas);
    }
}
