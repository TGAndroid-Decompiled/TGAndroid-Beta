package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class rca extends FrameLayout {
    public final uca a;

    public rca(uca ucaVar, Context context) {
        super(context);
        this.a = ucaVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        uca ucaVar = this.a;
        View contentView = ucaVar.getContentView();
        contentView.getLocationInWindow(r3);
        int[] iArr = {iArr[0] + ucaVar.E, iArr[1] + ucaVar.F};
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr2);
        if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
            motionEvent.offsetLocation(iArr2[0] - iArr[0], (gl.m + iArr2[1]) - iArr[1]);
            return contentView.dispatchTouchEvent(motionEvent);
        }
        if (!ucaVar.A && !ucaVar.D) {
            ucaVar.D = true;
            ucaVar.l(new qua[0]);
        }
        return true;
    }
}
