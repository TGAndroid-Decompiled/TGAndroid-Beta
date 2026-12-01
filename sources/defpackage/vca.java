package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class vca extends FrameLayout {
    public final yca a;

    public vca(yca ycaVar, Context context) {
        super(context);
        this.a = ycaVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yca ycaVar = this.a;
        View contentView = ycaVar.getContentView();
        contentView.getLocationInWindow(r3);
        int[] iArr = {iArr[0] + ycaVar.E, iArr[1] + ycaVar.F};
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr2);
        if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
            motionEvent.offsetLocation(iArr2[0] - iArr[0], (gl.m + iArr2[1]) - iArr[1]);
            return contentView.dispatchTouchEvent(motionEvent);
        }
        if (!ycaVar.A && !ycaVar.D) {
            ycaVar.D = true;
            ycaVar.l(new uua[0]);
        }
        return true;
    }
}
