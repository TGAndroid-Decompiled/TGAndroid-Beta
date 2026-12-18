package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class uoa extends FrameLayout {
    public final xoa a;

    public uoa(xoa xoaVar, Context context) {
        super(context);
        this.a = xoaVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xoa xoaVar = this.a;
        View contentView = xoaVar.getContentView();
        contentView.getLocationInWindow(r3);
        int[] iArr = {iArr[0] + xoaVar.F, iArr[1] + xoaVar.G};
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr2);
        if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
            motionEvent.offsetLocation(iArr2[0] - iArr[0], (cm.m + iArr2[1]) - iArr[1]);
            return contentView.dispatchTouchEvent(motionEvent);
        }
        if (!xoaVar.B && !xoaVar.E) {
            xoaVar.E = true;
            xoaVar.l(new j7b[0]);
        }
        return true;
    }
}
