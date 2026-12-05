package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class rea extends FrameLayout {
    public final uea a;

    public rea(uea ueaVar, Context context) {
        super(context);
        this.a = ueaVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        uea ueaVar = this.a;
        View contentView = ueaVar.getContentView();
        contentView.getLocationInWindow(r3);
        int[] iArr = {iArr[0] + ueaVar.F, iArr[1] + ueaVar.G};
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr2);
        if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
            motionEvent.offsetLocation(iArr2[0] - iArr[0], (pl.m + iArr2[1]) - iArr[1]);
            return contentView.dispatchTouchEvent(motionEvent);
        }
        if (!ueaVar.B && !ueaVar.E) {
            ueaVar.E = true;
            ueaVar.l(new axa[0]);
        }
        return true;
    }
}
