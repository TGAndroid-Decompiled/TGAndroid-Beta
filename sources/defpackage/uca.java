package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class uca extends FrameLayout {
    public final xca a;

    public uca(xca xcaVar, Context context) {
        super(context);
        this.a = xcaVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xca xcaVar = this.a;
        View contentView = xcaVar.getContentView();
        contentView.getLocationInWindow(r3);
        int[] iArr = {iArr[0] + xcaVar.E, iArr[1] + xcaVar.F};
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr2);
        if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
            motionEvent.offsetLocation(iArr2[0] - iArr[0], (gl.m + iArr2[1]) - iArr[1]);
            return contentView.dispatchTouchEvent(motionEvent);
        }
        if (!xcaVar.A && !xcaVar.D) {
            xcaVar.D = true;
            xcaVar.l(new tua[0]);
        }
        return true;
    }
}
