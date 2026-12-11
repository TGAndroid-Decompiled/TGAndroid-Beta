package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class pfa extends FrameLayout {
    public final sfa a;

    public pfa(sfa sfaVar, Context context) {
        super(context);
        this.a = sfaVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        sfa sfaVar = this.a;
        View contentView = sfaVar.getContentView();
        contentView.getLocationInWindow(r3);
        int[] iArr = {iArr[0] + sfaVar.F, iArr[1] + sfaVar.G};
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr2);
        if ((motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) && motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1] && motionEvent.getY() < contentView.getHeight() + iArr[1]) {
            motionEvent.offsetLocation(iArr2[0] - iArr[0], (am.m + iArr2[1]) - iArr[1]);
            return contentView.dispatchTouchEvent(motionEvent);
        }
        if (!sfaVar.B && !sfaVar.E) {
            sfaVar.E = true;
            sfaVar.l(new zxa[0]);
        }
        return true;
    }
}
