package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class lpa extends FrameLayout {
    public final opa a;

    public lpa(opa opaVar, Context context) {
        super(context);
        this.a = opaVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        opa opaVar = this.a;
        View contentView = opaVar.getContentView();
        contentView.getLocationInWindow(r3);
        int[] iArr = {iArr[0] + opaVar.F, iArr[1] + opaVar.G};
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr2);
        if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
            motionEvent.offsetLocation(iArr2[0] - iArr[0], (cn.m + iArr2[1]) - iArr[1]);
            return contentView.dispatchTouchEvent(motionEvent);
        }
        if (!opaVar.B && !opaVar.E) {
            opaVar.E = true;
            opaVar.l(new h8b[0]);
        }
        return true;
    }
}
