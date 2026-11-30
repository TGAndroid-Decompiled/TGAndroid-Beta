package defpackage;

import android.view.animation.OvershootInterpolator;
import org.telegram.ui.LaunchActivity;
public final class u85 extends nb5 {
    public final OvershootInterpolator d;
    public int e;
    public final lb5 f;

    public u85(lb5 lb5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = lb5Var;
        this.d = new OvershootInterpolator(1.5f);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u85.dispatchDraw(android.graphics.Canvas):void");
    }
}
