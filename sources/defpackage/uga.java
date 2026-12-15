package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class uga extends FrameLayout {
    public final xga a;

    public uga(xga xgaVar, Context context) {
        super(context);
        this.a = xgaVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xga xgaVar = this.a;
        View contentView = xgaVar.getContentView();
        contentView.getLocationInWindow(r3);
        int[] iArr = {iArr[0] + xgaVar.F, iArr[1] + xgaVar.G};
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr2);
        if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
            motionEvent.offsetLocation(iArr2[0] - iArr[0], (bm.m + iArr2[1]) - iArr[1]);
            return contentView.dispatchTouchEvent(motionEvent);
        }
        if (!xgaVar.B && !xgaVar.E) {
            xgaVar.E = true;
            xgaVar.l(new jza[0]);
        }
        return true;
    }
}
