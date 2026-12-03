package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class jda extends FrameLayout {
    public final mda a;

    public jda(mda mdaVar, Context context) {
        super(context);
        this.a = mdaVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mda mdaVar = this.a;
        View contentView = mdaVar.getContentView();
        contentView.getLocationInWindow(r3);
        int[] iArr = {iArr[0] + mdaVar.E, iArr[1] + mdaVar.F};
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr2);
        if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
            motionEvent.offsetLocation(iArr2[0] - iArr[0], (ol.m + iArr2[1]) - iArr[1]);
            return contentView.dispatchTouchEvent(motionEvent);
        }
        if (!mdaVar.A && !mdaVar.D) {
            mdaVar.D = true;
            mdaVar.l(new mva[0]);
        }
        return true;
    }
}
