package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class kda extends FrameLayout {
    public final nda a;

    public kda(nda ndaVar, Context context) {
        super(context);
        this.a = ndaVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        nda ndaVar = this.a;
        View contentView = ndaVar.getContentView();
        contentView.getLocationInWindow(r3);
        int[] iArr = {iArr[0] + ndaVar.E, iArr[1] + ndaVar.F};
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr2);
        if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
            motionEvent.offsetLocation(iArr2[0] - iArr[0], (pl.m + iArr2[1]) - iArr[1]);
            return contentView.dispatchTouchEvent(motionEvent);
        }
        if (!ndaVar.A && !ndaVar.D) {
            ndaVar.D = true;
            ndaVar.l(new nva[0]);
        }
        return true;
    }
}
