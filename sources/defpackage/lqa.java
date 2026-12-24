package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class lqa extends FrameLayout {
    public final oqa a;

    public lqa(oqa oqaVar, Context context) {
        super(context);
        this.a = oqaVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        oqa oqaVar = this.a;
        View contentView = oqaVar.getContentView();
        contentView.getLocationInWindow(r3);
        int[] iArr = {iArr[0] + oqaVar.F, iArr[1] + oqaVar.G};
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr2);
        if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
            motionEvent.offsetLocation(iArr2[0] - iArr[0], (cn.m + iArr2[1]) - iArr[1]);
            return contentView.dispatchTouchEvent(motionEvent);
        }
        if (!oqaVar.B && !oqaVar.E) {
            oqaVar.E = true;
            oqaVar.l(new g9b[0]);
        }
        return true;
    }
}
