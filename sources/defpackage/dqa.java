package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class dqa extends FrameLayout {
    public final gqa a;

    public dqa(gqa gqaVar, Context context) {
        super(context);
        this.a = gqaVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        gqa gqaVar = this.a;
        View contentView = gqaVar.getContentView();
        contentView.getLocationInWindow(r3);
        int[] iArr = {iArr[0] + gqaVar.F, iArr[1] + gqaVar.G};
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr2);
        if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
            motionEvent.offsetLocation(iArr2[0] - iArr[0], (an.m + iArr2[1]) - iArr[1]);
            return contentView.dispatchTouchEvent(motionEvent);
        }
        if (!gqaVar.B && !gqaVar.E) {
            gqaVar.E = true;
            gqaVar.l(new z8b[0]);
        }
        return true;
    }
}
