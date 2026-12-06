package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class cfa extends FrameLayout {
    public final ffa a;

    public cfa(ffa ffaVar, Context context) {
        super(context);
        this.a = ffaVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ffa ffaVar = this.a;
        View contentView = ffaVar.getContentView();
        contentView.getLocationInWindow(r3);
        int[] iArr = {iArr[0] + ffaVar.F, iArr[1] + ffaVar.G};
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr2);
        if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
            motionEvent.offsetLocation(iArr2[0] - iArr[0], (ul.m + iArr2[1]) - iArr[1]);
            return contentView.dispatchTouchEvent(motionEvent);
        }
        if (!ffaVar.B && !ffaVar.E) {
            ffaVar.E = true;
            ffaVar.l(new jxa[0]);
        }
        return true;
    }
}
