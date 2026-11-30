package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class laa extends FrameLayout {
    public final oaa a;

    public laa(oaa oaaVar, Context context) {
        super(context);
        this.a = oaaVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        oaa oaaVar = this.a;
        View contentView = oaaVar.getContentView();
        contentView.getLocationInWindow(r3);
        int[] iArr = {iArr[0] + oaaVar.E, iArr[1] + oaaVar.F};
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr2);
        if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
            motionEvent.offsetLocation(iArr2[0] - iArr[0], (gl.m + iArr2[1]) - iArr[1]);
            return contentView.dispatchTouchEvent(motionEvent);
        }
        if (!oaaVar.A && !oaaVar.D) {
            oaaVar.D = true;
            oaaVar.l(new hsa[0]);
        }
        return true;
    }
}
