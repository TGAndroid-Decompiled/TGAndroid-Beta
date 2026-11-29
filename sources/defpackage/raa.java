package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class raa extends FrameLayout {
    public final uaa a;

    public raa(uaa uaaVar, Context context) {
        super(context);
        this.a = uaaVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        uaa uaaVar = this.a;
        View contentView = uaaVar.getContentView();
        contentView.getLocationInWindow(r3);
        int[] iArr = {iArr[0] + uaaVar.E, iArr[1] + uaaVar.F};
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr2);
        if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
            motionEvent.offsetLocation(iArr2[0] - iArr[0], (hm.m + iArr2[1]) - iArr[1]);
            return contentView.dispatchTouchEvent(motionEvent);
        }
        if (!uaaVar.A && !uaaVar.D) {
            uaaVar.D = true;
            uaaVar.l(new qsa[0]);
        }
        return true;
    }
}
