package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class rba extends FrameLayout {
    public final uba a;

    public rba(uba ubaVar, Context context) {
        super(context);
        this.a = ubaVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        uba ubaVar = this.a;
        View contentView = ubaVar.getContentView();
        contentView.getLocationInWindow(r3);
        int[] iArr = {iArr[0] + ubaVar.E, iArr[1] + ubaVar.F};
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr2);
        if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
            motionEvent.offsetLocation(iArr2[0] - iArr[0], (hl.m + iArr2[1]) - iArr[1]);
            return contentView.dispatchTouchEvent(motionEvent);
        }
        if (!ubaVar.A && !ubaVar.D) {
            ubaVar.D = true;
            ubaVar.l(new pta[0]);
        }
        return true;
    }
}
